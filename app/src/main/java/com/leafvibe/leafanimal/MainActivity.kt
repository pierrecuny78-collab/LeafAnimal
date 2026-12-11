package com.leafvibe.leafanimal
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
private data class Animal(val name:String,val group:String,val facts:String)
private val animals=listOf(Animal("Lion","Mammifères","Grand félin social des savanes africaines."),Animal("Éléphant d'Afrique","Mammifères","Grand herbivore doté d'une trompe très polyvalente."),Animal("Dauphin","Mammifères marins","Mammifère marin qui utilise l'écholocation."),Animal("Aigle royal","Oiseaux","Rapace puissant adapté au vol plané."),Animal("Manchot empereur","Oiseaux","Oiseau marin adapté aux eaux froides antarctiques."),Animal("Tortue verte","Reptiles","Tortue marine migratrice, herbivore à l'âge adulte."),Animal("Grenouille rousse","Amphibiens","Amphibien dont le cycle de vie comprend une métamorphose."),Animal("Abeille domestique","Insectes","Insecte pollinisateur vivant en colonie."),Animal("Pieuvre","Invertébrés marins","Mollusque intelligent doté de huit bras."),Animal("Loup gris","Mammifères","Canidé social vivant souvent en meute."))
class MainActivity:ComponentActivity(){override fun onCreate(savedInstanceState:Bundle?){super.onCreate(savedInstanceState);setContent{AnimalHome()}}}
@OptIn(ExperimentalMaterial3Api::class)
@Composable private fun AnimalHome(){var q by remember{mutableStateOf("")};var group by remember{mutableStateOf("Tous")};var chosen by remember{mutableStateOf<Animal?>(null)};var tab by remember{mutableStateOf("Découvrir")};val context=androidx.compose.ui.platform.LocalContext.current;val prefs=remember{context.getSharedPreferences("leaf_animal",0)};var fav by remember{mutableStateOf(prefs.getStringSet("favorites", emptySet())?.toSet()?: emptySet())};val groups=listOf("Tous","Mammifères","Oiseaux","Reptiles","Amphibiens","Insectes","Invertébrés marins");val filtered=animals.filter{(group=="Tous"||it.group==group)&&(it.name.contains(q,true)||it.facts.contains(q,true))}
MaterialTheme(colorScheme=lightColorScheme(primary=Color(0xFF55834B))){Scaffold(topBar={TopAppBar(title={Column { Text("LeafAnimal"); Text("Animaux du monde", style=MaterialTheme.typography.labelSmall) }})}){p->LazyColumn(Modifier.fillMaxSize().padding(p).padding(16.dp),verticalArrangement=Arrangement.spacedBy(12.dp)){
item{Text("La biodiversité à découvrir",style=MaterialTheme.typography.headlineSmall);Text("Espèces, habitats, alimentation, comportements et protection de la faune.")}
item{Row(horizontalArrangement=Arrangement.spacedBy(8.dp)){listOf("Découvrir","Favoris","Quiz").forEach{FilterChip(selected=tab==it,onClick={tab=it},label={Text(it)})}}}
if(tab=="Quiz"){item{Text("Question nature",style=MaterialTheme.typography.titleLarge);Text("Quel groupe comprend les grenouilles ?");var answer by remember{mutableStateOf("")};listOf("Reptiles","Amphibiens","Mammifères").forEach{Row{RadioButton(selected=answer==it,onClick={answer=it});Text(it,Modifier.padding(top=12.dp))}};Text(if(answer=="Amphibiens")"Bravo !" else if(answer.isNotEmpty())"Réessaie." else "Choisis une réponse.")}}
else{item{OutlinedTextField(q,{q=it},Modifier.fillMaxWidth(),label={Text("Rechercher une espèce")},singleLine=true)};item{androidx.compose.foundation.lazy.LazyRow(horizontalArrangement=Arrangement.spacedBy(6.dp)){items(groups){g->FilterChip(selected=group==g,onClick={group=g},label={Text(g)})}}}
val shown=if(tab=="Favoris")filtered.filter{fav.contains(it.name)}else filtered
items(shown){a->ElevatedCard(onClick={chosen=a},modifier=Modifier.fillMaxWidth()){Row(Modifier.padding(14.dp)){Column(Modifier.weight(1f)){Text(a.name,style=MaterialTheme.typography.titleMedium);Text(a.group,style=MaterialTheme.typography.labelMedium);Text(a.facts)};TextButton(onClick={fav=if(fav.contains(a.name))fav-a.name else fav+a.name;prefs.edit().putStringSet("favorites",fav).apply()}){Text(if(fav.contains(a.name))"★" else "☆")}}}}
}
chosen?.let{a->item{ElevatedCard{Column(Modifier.padding(16.dp),verticalArrangement=Arrangement.spacedBy(8.dp)){Text(a.name,style=MaterialTheme.typography.titleLarge);Text(a.group);Text(a.facts);Text("Fiche à enrichir : répartition, habitat, alimentation, reproduction, menaces, statut de conservation, photos et sources.");OutlinedButton(onClick={chosen=null}){Text("Retour")}}}}}
}}}}

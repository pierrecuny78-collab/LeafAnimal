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
private val animals=listOf(Animal("Lion","Mammifères","Grand félin social des savanes africaines."),Animal("Éléphant d'Afrique","Mammifères","Grand herbivore doté d'une trompe très polyvalente."),Animal("Dauphin","Mammifères marins","Mammifère marin qui utilise l'écholocation."),Animal("Aigle royal","Oiseaux","Rapace puissant adapté au vol plané."),Animal("Manchot empereur","Oiseaux","Oiseau marin adapté aux eaux froides antarctiques."),Animal("Tortue verte","Reptiles","Tortue marine migratrice, herbivore à l'âge adulte."),Animal("Grenouille rousse","Amphibiens","Amphibien dont le cycle de vie comprend une métamorphose."),Animal("Abeille domestique","Insectes","Insecte pollinisateur vivant en colonie."),Animal("Pieuvre","Mollusques marins","Mollusque intelligent doté de huit bras."),Animal("Loup gris","Mammifères","Canidé social vivant souvent en meute."),Animal("Renard roux","Mammifères","Canidé opportuniste présent dans de nombreux milieux."),Animal("Girafe","Mammifères","Grand herbivore africain reconnaissable à son long cou."),Animal("Ours brun","Mammifères","Grand omnivore vivant dans des forêts et montagnes."),Animal("Hérisson d’Europe","Mammifères","Petit mammifère insectivore qui se met en boule."),Animal("Panda géant","Mammifères","Ours principalement herbivore, associé aux forêts de bambous."),Animal("Requin blanc","Poissons","Grand poisson prédateur des mers tempérées."),Animal("Poisson-clown","Poissons","Poisson récifal vivant en association avec des anémones."),Animal("Hibou grand-duc","Oiseaux","Grand rapace nocturne aux aigrettes caractéristiques."),Animal("Caméléon panthère","Reptiles","Lézard arboricole capable de changer de couleur."),Animal("Salamandre tachetée","Amphibiens","Amphibien reconnaissable à ses taches jaunes."),Animal("Tarentule","Arachnides","Araignée robuste qui capture de petites proies."),Animal("Crabe vert","Crustacés","Crustacé côtier vivant dans les zones littorales."))
class MainActivity:ComponentActivity(){override fun onCreate(savedInstanceState:Bundle?){super.onCreate(savedInstanceState);setContent{AnimalHome()}}}
@OptIn(ExperimentalMaterial3Api::class)
@Composable private fun AnimalHome(){var q by remember{mutableStateOf("")};var group by remember{mutableStateOf("Tous")};var chosen by remember{mutableStateOf<Animal?>(null)};var tab by remember{mutableStateOf("Découvrir")};val context=androidx.compose.ui.platform.LocalContext.current;val prefs=remember{context.getSharedPreferences("leaf_animal",0)};var fav by remember{mutableStateOf(prefs.getStringSet("favorites", emptySet())?.toSet()?: emptySet())};val groups=listOf("Tous","Mammifères","Oiseaux","Reptiles","Amphibiens","Poissons","Insectes","Arachnides","Crustacés","Mollusques marins");val filtered=animals.filter{(group=="Tous"||it.group==group)&&(it.name.contains(q,true)||it.facts.contains(q,true))}
MaterialTheme(colorScheme=lightColorScheme(primary=Color(0xFF55834B))){Scaffold(topBar={TopAppBar(title={Column { Text("LeafAnimal"); Text("Animaux du monde", style=MaterialTheme.typography.labelSmall) }})}){p->LazyColumn(Modifier.fillMaxSize().padding(p).padding(16.dp),verticalArrangement=Arrangement.spacedBy(12.dp)){
item{Text("La biodiversité à découvrir",style=MaterialTheme.typography.headlineSmall);Text("Espèces, habitats, alimentation, comportements et protection de la faune.")}
item{Row(horizontalArrangement=Arrangement.spacedBy(8.dp)){listOf("Découvrir","Favoris","Quiz").forEach{FilterChip(selected=tab==it,onClick={tab=it},label={Text(it)})}}}
if(tab=="Quiz"){item{QuizPanel("Quiz biodiversité",listOf(QuizQuestion("Quel groupe comprend les grenouilles ?","Amphibiens",listOf("Reptiles","Amphibiens","Mammifères")),QuizQuestion("Quel animal est un mammifère marin ?","Dauphin",listOf("Dauphin","Requin","Pieuvre")),QuizQuestion("Quel animal est un pollinisateur ?","Abeille",listOf("Loup","Abeille","Tortue")),QuizQuestion("Quel groupe comprend les araignées ?","Arachnides",listOf("Insectes","Arachnides","Crustacés")),QuizQuestion("Quel animal est un grand félin ?","Lion",listOf("Lion","Girafe","Hérisson"))),prefs)}}else{item{OutlinedTextField(q,{q=it},Modifier.fillMaxWidth(),label={Text("Rechercher une espèce")},singleLine=true)};item{androidx.compose.foundation.lazy.LazyRow(horizontalArrangement=Arrangement.spacedBy(6.dp)){items(groups){g->FilterChip(selected=group==g,onClick={group=g},label={Text(g)})}}}
val shown=if(tab=="Favoris")filtered.filter{fav.contains(it.name)}else filtered
if(shown.isEmpty())item{Text("Aucune espèce dans cette sélection. Modifie le filtre ou la recherche.")}
items(shown){a->ElevatedCard(onClick={chosen=a},modifier=Modifier.fillMaxWidth()){Row(Modifier.padding(14.dp)){Column(Modifier.weight(1f)){Text(a.name,style=MaterialTheme.typography.titleMedium);Text(a.group,style=MaterialTheme.typography.labelMedium);Text(a.facts)};TextButton(onClick={fav=if(fav.contains(a.name))fav-a.name else fav+a.name;prefs.edit().putStringSet("favorites",fav).apply()}){Text(if(fav.contains(a.name))"★" else "☆")}}}}
}
chosen?.let{a->item{ElevatedCard{Column(Modifier.padding(16.dp),verticalArrangement=Arrangement.spacedBy(8.dp)){Text(a.name,style=MaterialTheme.typography.titleLarge);Text(a.group);Text(a.facts);Text("Fiche à enrichir : répartition, habitat, alimentation, reproduction, menaces, statut de conservation, photos et sources.");OutlinedButton(onClick={chosen=null}){Text("Retour")}}}}}
}}}}


private data class QuizQuestion(val prompt:String,val answer:String,val choices:List<String>)
@Composable
private fun QuizPanel(title:String,questions:List<QuizQuestion>,prefs:android.content.SharedPreferences){
 var index by remember{mutableStateOf(0)}
 var score by remember{mutableStateOf(0)}
 var selected by remember{mutableStateOf("")}
 Column(verticalArrangement=Arrangement.spacedBy(10.dp)){
  Text(title,style=MaterialTheme.typography.titleLarge)
  if(index<questions.size){
   val question=questions[index]
   Text("Question ${index+1} / ${questions.size}")
   Text(question.prompt)
   question.choices.forEach{choice->
    Row{
     RadioButton(selected=selected==choice,onClick={selected=choice})
     Text(choice,Modifier.padding(top=12.dp))
    }
   }
   if(selected.isNotEmpty()){
    Text(if(selected==question.answer)"Bonne réponse !" else "Réponse attendue : ${question.answer}")
    Button(onClick={
     val updated=score+(if(selected==question.answer)1 else 0)
     score=updated
     prefs.edit().putInt("best_quiz",maxOf(prefs.getInt("best_quiz",0),updated)).apply()
     selected=""
     index++
    }){
     Text(if(index==questions.lastIndex)"Voir le résultat" else "Question suivante")
    }
   }
  }else{
   Text("Résultat : $score / ${questions.size}",style=MaterialTheme.typography.headlineSmall)
   Text("Meilleur score : ${prefs.getInt("best_quiz",0)} / ${questions.size}")
   Button(onClick={index=0;score=0;selected=""}){Text("Recommencer")}
  }
 }
}

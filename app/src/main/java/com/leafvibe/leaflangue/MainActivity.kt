package com.leafvibe.leaflangue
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
class MainActivity : ComponentActivity() { override fun onCreate(savedInstanceState: Bundle?) { super.onCreate(savedInstanceState); setContent { Home() } } }
@OptIn(ExperimentalMaterial3Api::class)
@Composable private fun Home() {
 val languages = listOf("Français","English","Español","العربية","中文","हिन्दी","Português","Русский","日本語","Deutsch","Italiano","한국어","Türkçe","বাংলা","Kiswahili")
 var query by remember { mutableStateOf("") }; var selected by remember { mutableStateOf<String?>(null) }
 val filtered = languages.filter { it.contains(query,true) }
 MaterialTheme(colorScheme = lightColorScheme(primary = Color(0xFF3157B7))) {
 Scaffold(topBar={ TopAppBar(title={ Text("LeafLangue • Langues du monde") }) }) { p ->
 LazyColumn(Modifier.fillMaxSize().padding(p).padding(16.dp), verticalArrangement=Arrangement.spacedBy(12.dp)) {
 item { Text("Apprendre et pratiquer les langues du monde entier",style=MaterialTheme.typography.titleLarge); Text("Langues, alphabets, vocabulaire, grammaire, prononciation et exercices.") }
 item { OutlinedTextField(query,{query=it},Modifier.fillMaxWidth(),label={Text("Rechercher une langue")},singleLine=true) }
 item { Text("Langues disponibles",style=MaterialTheme.typography.titleMedium) }
 items(filtered) { lang -> ElevatedCard(onClick={selected=lang},modifier=Modifier.fillMaxWidth()) { Column(Modifier.padding(14.dp)) { Text(lang,style=MaterialTheme.typography.titleMedium); Text("Ouvrir le parcours et les fiches →") } } }
 selected?.let { lang -> item { ElevatedCard { Column(Modifier.padding(14.dp),verticalArrangement=Arrangement.spacedBy(8.dp)) { Text(lang,style=MaterialTheme.typography.titleLarge); Text("Parcours à construire : alphabet et sons, vocabulaire, expressions, grammaire, compréhension, conversation, écriture et quiz."); OutlinedButton(onClick={selected=null}) { Text("Retour") } } } } }
 item { Text("Objectif : catalogue extensible à toutes les langues et variantes régionales, avec prise en charge des écritures RTL et des alphabets non latins.",style=MaterialTheme.typography.bodySmall) }
 }
 }
 }
}

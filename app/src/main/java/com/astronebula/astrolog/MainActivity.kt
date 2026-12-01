package com.astronebula.astrolog

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

private val violet = Color(0xFF9B6DFF)
private val muted = Color(0xFFBEB6D6)

class MainActivity : ComponentActivity() {
 override fun onCreate(savedInstanceState: Bundle?) { super.onCreate(savedInstanceState); setContent { AstrologApp() } }
}

@Composable fun AstrologApp() {
 var tab by remember { mutableStateOf("Home") }
 var version by remember { mutableStateOf("1.21.4") }
 val tabs = listOf("Home","Versions","Mods","Library","Settings")
 MaterialTheme(colorScheme = darkColorScheme(primary=violet, background=Color(0xFF090713), surface=Color(0xFF171329))) {
  Column(Modifier.fillMaxSize().background(Brush.verticalGradient(listOf(Color(0xFF30205A),Color(0xFF0D0A1B),Color(0xFF070610)))).padding(horizontal=18.dp)) {
   Row(Modifier.fillMaxWidth().padding(top=24.dp,bottom=20.dp), verticalAlignment=Alignment.CenterVertically) {
    Column(Modifier.weight(1f)) { Text("ASTROLOG",color=Color.White,fontSize=26.sp,fontWeight=FontWeight.Black,letterSpacing=1.sp); Text("MINECRAFT JAVA LAUNCHER",color=muted,fontSize=9.sp,letterSpacing=2.sp) }
    Icon(Icons.Default.AccountCircle,contentDescription="Accounts",tint=Color.White,modifier=Modifier.size(34.dp))
   }
   when(tab) {
    "Home" -> Home(version,{version=it})
    "Versions" -> Versions(version,{version=it})
    "Mods" -> Panel("MODRINTH","Discover mods, shaders and resource packs. Direct Modrinth installation will be connected with the game engine.")
    "Library" -> Panel("YOUR LIBRARY","Your installed Minecraft profiles and content will appear here once the Java engine is integrated.")
    else -> Panel("SETTINGS","Launcher preferences • Accounts • Java runtime • Storage")
   }
   Spacer(Modifier.weight(1f))
   NavigationBar(containerColor=Color(0xEE100D20)) {
    tabs.forEach { t -> NavigationBarItem(selected=tab==t,onClick={tab=t},icon={Icon(when(t){"Home"->Icons.Default.Home;"Versions"->Icons.Default.Tune;"Mods"->Icons.Default.Extension;"Library"->Icons.Default.Inventory2;else->Icons.Default.Settings},contentDescription=t)},label={Text(t,fontSize=10.sp)}) }
   }
  }
 }
}

@Composable private fun Home(version:String,onVersion:(String)->Unit) {
 Column(verticalArrangement=Arrangement.spacedBy(16.dp)) {
  Card(colors=CardDefaults.cardColors(containerColor=Color(0x88362960)),shape=RoundedCornerShape(24.dp),modifier=Modifier.fillMaxWidth()) {
   Column(Modifier.padding(20.dp)) {
    Text("WELCOME BACK",color=muted,fontSize=10.sp,letterSpacing=2.sp)
    Text("Your universe.\nYour adventure.",color=Color.White,fontSize=27.sp,fontWeight=FontWeight.Bold)
    Spacer(Modifier.height(18.dp)); Text("SELECTED VERSION",color=muted,fontSize=10.sp)
    Row(verticalAlignment=Alignment.CenterVertically) { Text(version,color=Color.White,fontSize=20.sp,fontWeight=FontWeight.SemiBold,modifier=Modifier.weight(1f)); TextButton(onClick={onVersion("1.21.4")}) { Text("CHANGE") } }
    Button(onClick={},modifier=Modifier.fillMaxWidth().height(54.dp),shape=RoundedCornerShape(16.dp)) { Icon(Icons.Default.PlayArrow,contentDescription=null); Spacer(Modifier.width(8.dp)); Text("PLAY",fontWeight=FontWeight.Bold,letterSpacing=2.sp) }
    Text("Game engine is not connected yet — Play is a visual placeholder.",color=muted,fontSize=10.sp)
   }
  }
  Text("QUICK ACCESS",color=Color.White,fontWeight=FontWeight.Bold,letterSpacing=1.sp)
  LazyRow(horizontalArrangement=Arrangement.spacedBy(10.dp)) {
   items(listOf("Mods","Shaders","Resource packs","Accounts")) { label -> Card(colors=CardDefaults.cardColors(containerColor=Color(0xCC1A1630)),shape=RoundedCornerShape(16.dp)) { Column(Modifier.width(112.dp).padding(14.dp)) { Icon(Icons.Default.AutoAwesome,contentDescription=null,tint=violet); Spacer(Modifier.height(10.dp)); Text(label,color=Color.White,fontSize=12.sp) } } }
  }
  Card(colors=CardDefaults.cardColors(containerColor=Color(0xCC17142A)),shape=RoundedCornerShape(18.dp),modifier=Modifier.fillMaxWidth()) {
   Row(Modifier.padding(16.dp),verticalAlignment=Alignment.CenterVertically) { Icon(Icons.Default.Public,contentDescription=null,tint=violet,modifier=Modifier.size(28.dp)); Spacer(Modifier.width(12.dp)); Column { Text("CHERRYMC PARTNER SERVER",color=Color.White,fontSize=11.sp,fontWeight=FontWeight.Bold); Text("Lifestyle SMP • cherrymc.online",color=muted,fontSize=12.sp) } }
  }
 }
}

@Composable private fun Versions(selected:String,onSelect:(String)->Unit) {
 Column(verticalArrangement=Arrangement.spacedBy(10.dp)) {
  Text("VERSION MANAGER",color=Color.White,fontSize=22.sp,fontWeight=FontWeight.Bold)
  Text("Select a Minecraft Java profile",color=muted)
  listOf("1.21.4","1.21.1","1.20.4","1.20.1","1.19.4").forEach { v ->
   Card(colors=CardDefaults.cardColors(containerColor=Color(0xCC1A1630)),modifier=Modifier.fillMaxWidth().clickable{onSelect(v)}) {
    Row(Modifier.padding(16.dp),verticalAlignment=Alignment.CenterVertically) { Text("Minecraft $v",color=Color.White,modifier=Modifier.weight(1f)); if(selected==v) Icon(Icons.Default.CheckCircle,contentDescription="Selected",tint=violet) }
   }
  }
  Text("Version selection UI only; downloads and launching require engine integration.",color=muted,fontSize=11.sp)
 }
}
@Composable private fun Panel(title:String,body:String) { Column(verticalArrangement=Arrangement.spacedBy(12.dp)) { Text(title,color=Color.White,fontSize=22.sp,fontWeight=FontWeight.Bold); Text(body,color=muted,fontSize=14.sp) } }

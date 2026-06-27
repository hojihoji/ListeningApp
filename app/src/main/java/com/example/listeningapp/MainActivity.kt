package com.example.listeningapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.listeningapp.ui.theme.ListeningAppTheme

data class Scenario(val id: Int, val title: String)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            ListeningAppTheme {
                val navController = rememberNavController()
                NavHost(
                    navController = navController,
                    startDestination = "scenario_list"
                ) {
                    // シナリオ選択画面
                    composable("scenario_list") {
                        ScenarioListScreen(
                            scenarios = listOf(
                                Scenario(1, "Scenario 1"),
                                Scenario(2, "Scenario 2"),
                                Scenario(3, "Scenario 3"),
                            ),
                            onScenarioClick = { scenario ->
                                navController.navigate("player/${scenario.id}")
                            }
                        )
                    }
                    // プレイヤー画面（次のステップで中身を作ります）
                    composable("player/{scenarioId}") { backStackEntry ->
                        val scenarioId = backStackEntry.arguments?.getString("scenarioId") ?: "1"
                        PlayerScreen(scenarioId = scenarioId, navController = navController)
                    }
                }
            }
        }
    }
}

@Composable
fun ScenarioListScreen(
    scenarios: List<Scenario>,
    onScenarioClick: (Scenario) -> Unit
) {
    Column(modifier = Modifier.fillMaxSize()) {
        Text(
            text = "英語リスニング練習",
            fontSize = 22.sp,
            modifier = Modifier.padding(16.dp)
        )
        HorizontalDivider()
        LazyColumn {
            items(scenarios) { scenario ->
                Text(
                    text = "📄 ${scenario.title}",
                    fontSize = 18.sp,
                    modifier = Modifier
                        .fillMaxWidth()
                        .clickable { onScenarioClick(scenario) }
                        .padding(16.dp)
                )
                HorizontalDivider()
            }
        }
    }
}

// プレイヤー画面（仮の表示）
@Composable
fun PlayerScreen(scenarioId: String, navController: NavController) {
    Column(modifier = Modifier.fillMaxSize().padding(16.dp)) {
        Button(onClick = { navController.popBackStack() }) {
            Text("← 戻る")
        }
        Spacer(modifier = Modifier.height(16.dp))
        Text(
            text = "Scenario $scenarioId のプレイヤー画面",
            fontSize = 20.sp
        )
        Spacer(modifier = Modifier.height(8.dp))
        Text(
            text = "（ここにTranscriptと音声プレイヤーを追加します）",
            fontSize = 14.sp
        )
    }
}
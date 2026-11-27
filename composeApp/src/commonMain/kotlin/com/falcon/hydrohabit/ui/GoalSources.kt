package com.falcon.hydrohabit.ui

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.Info
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalUriHandler
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.falcon.hydrohabit.ui.theme.primaryBlack
import com.falcon.hydrohabit.ui.theme.waterColor

/**
 * The sources behind the daily water goal (WaterIntakeCalculator), shown in the app with links.
 * App Store guideline 1.4.1 (rejection of 1.0 (3), 27 Nov 2026): health recommendations and calculations need
 * citations that are easy for the user to find. Reachable from the goal result screen, the Home goal (ⓘ) and Settings.
 */
object GoalSources {
    data class Source(val label: String, val url: String)

    val explanation = listOf(
        "We start from the US Institute of Medicine's Adequate Intake of water from drinks for adults: " +
            "about 3.0 litres a day for men and 2.2 litres for women.",
        "We scale that to your body size (height and weight) with the Mosteller body-surface-area formula.",
        "If you exercise, we add water for training, in line with the American College of Sports Medicine's " +
            "guidance of 0.4–0.8 litres per hour of exercise.",
    )

    const val DISCLAIMER = "This is an estimate for healthy adults in a temperate climate, not medical advice. " +
        "If you're pregnant, breastfeeding, unwell, or have a kidney or heart condition, ask your doctor how much to drink."

    val sources = listOf(
        Source(
            "Institute of Medicine (2005). Dietary Reference Intakes for Water, Potassium, Sodium, Chloride, " +
                "and Sulfate. The National Academies Press.",
            "https://nap.nationalacademies.org/catalog/10925",
        ),
        Source(
            "Sawka MN, et al. (2007). American College of Sports Medicine position stand: Exercise and fluid " +
                "replacement. Medicine & Science in Sports & Exercise 39(2):377–390.",
            "https://pubmed.ncbi.nlm.nih.gov/17277604/",
        ),
        Source(
            "Mosteller RD (1987). Simplified calculation of body-surface area. " +
                "New England Journal of Medicine 317(17):1098.",
            "https://pubmed.ncbi.nlm.nih.gov/3657876/",
        ),
    )
}

/** "ⓘ How is this calculated? Sources", the link that opens [GoalSourcesDialog]. */
@Composable
fun GoalSourcesLink(onClick: () -> Unit, modifier: Modifier = Modifier, label: String = "How is this calculated? Sources") {
    Row(
        modifier = modifier
            .heightIn(min = 44.dp)
            .clickable(role = Role.Button, onClickLabel = label, onClick = onClick)
            .padding(horizontal = 8.dp)
            .testTag("goalSourcesLink"),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        Icon(Icons.Outlined.Info, contentDescription = null, tint = waterColor, modifier = Modifier.size(16.dp))
        Spacer(Modifier.width(6.dp))
        Text(label, style = TextStyle(fontSize = 13.sp, color = waterColor, fontWeight = FontWeight(500)))
    }
}

@Composable
fun GoalSourcesDialog(onDismiss: () -> Unit) {
    val uriHandler = LocalUriHandler.current
    AlertDialog(
        onDismissRequest = onDismiss,
        modifier = Modifier.testTag("goalSourcesDialog"),
        title = { Text("How your daily goal is calculated", style = TextStyle(fontSize = 18.sp, color = primaryBlack, fontWeight = FontWeight(600))) },
        text = {
            Column(Modifier.verticalScroll(rememberScrollState())) {
                GoalSources.explanation.forEach {
                    Text("• $it", style = TextStyle(fontSize = 14.sp, color = primaryBlack))
                    Spacer(Modifier.height(6.dp))
                }
                Spacer(Modifier.height(6.dp))
                Text("Sources", style = TextStyle(fontSize = 15.sp, color = primaryBlack, fontWeight = FontWeight(600)))
                Spacer(Modifier.height(4.dp))
                GoalSources.sources.forEachIndexed { i, s ->
                    Column(
                        Modifier
                            .fillMaxWidth()
                            .clickable(role = Role.Button, onClickLabel = "Open source ${i + 1}") { uriHandler.openUri(s.url) }
                            .padding(vertical = 6.dp)
                            .testTag("goalSource$i")
                    ) {
                        Text("${i + 1}. ${s.label}", style = TextStyle(fontSize = 13.sp, color = primaryBlack))
                        Text(s.url, style = TextStyle(fontSize = 13.sp, color = waterColor, textDecoration = TextDecoration.Underline))
                    }
                }
                Spacer(Modifier.height(8.dp))
                Text(GoalSources.DISCLAIMER, style = TextStyle(fontSize = 12.sp, color = Color(0xFF6E6E73)))
            }
        },
        confirmButton = { TextButton(onClick = onDismiss) { Text("Close", color = waterColor) } },
        containerColor = Color.White,                    // the app's own surface, not Material's default tint
    )
}

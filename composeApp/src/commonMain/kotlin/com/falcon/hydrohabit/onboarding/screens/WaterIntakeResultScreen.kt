package com.falcon.hydrohabit.onboarding.screens

import com.falcon.hydrohabit.tracking.formatMl
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.wrapContentSize
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.falcon.hydrohabit.onboarding.components.OnBoardingButtons
import com.falcon.hydrohabit.onboarding.components.OnboardingIndicator
import com.falcon.hydrohabit.ui.theme.fontFamily
import com.falcon.hydrohabit.ui.theme.fontFamilyLight
import com.falcon.hydrohabit.ui.theme.primaryBlack
import com.falcon.hydrohabit.ui.theme.primaryBlackLight
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import com.falcon.hydrohabit.ui.GoalSourcesDialog
import com.falcon.hydrohabit.ui.GoalSourcesLink

@Composable
fun OnBoardingWaterIntakeResultScreen(
    modifier: Modifier = Modifier,
    onWaterIntake: String,
    getNavigate: () -> Unit,
    getBack: () -> Unit,
) {
    var showSources by remember { mutableStateOf(false) }
    Column(
        modifier = modifier.fillMaxSize(),
        verticalArrangement = Arrangement.SpaceEvenly,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Column(
            modifier = Modifier
                .wrapContentSize()
                .weight(1f)
                .fillMaxWidth()
                .padding(horizontal = 16.dp),
            verticalArrangement = Arrangement.SpaceAround,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(
                text = "Your Water Intake",
                style = TextStyle(
                    fontSize = 16.sp,
                    fontFamily = fontFamily,
                    fontWeight = FontWeight(600),
                    color = primaryBlackLight,
                    textAlign = TextAlign.Center,
                ),
                modifier = Modifier.fillMaxWidth()
            )
            Spacer(modifier = Modifier.height(30.dp))
            Text(
                text = "Here is your daily water goal",
                style = TextStyle(
                    fontSize = 15.sp,
                    fontFamily = fontFamilyLight,
                    fontWeight = FontWeight(200),
                    color = primaryBlackLight,
                    textAlign = TextAlign.Center,
                ),
                modifier = Modifier.fillMaxWidth().padding(horizontal = 20.dp)
            )
            Spacer(modifier = Modifier.height(10.dp))

            Text(
                text = onWaterIntake.removeSuffix(" ml").toIntOrNull()?.let { formatMl(it) } ?: onWaterIntake,
                style = TextStyle(
                    fontSize = 45.sp,
                    fontFamily = fontFamilyLight,
                    fontWeight = FontWeight(700),
                    color = primaryBlack,
                    textAlign = TextAlign.Center,
                ),
                modifier = Modifier.fillMaxWidth().padding(horizontal = 20.dp)
            )
            Spacer(modifier = Modifier.height(16.dp))
            Text(
                text = "Based on Institute of Medicine reference intakes for your " +
                    "body size and activity. An estimate for healthy adults, not medical advice. " +
                    "Update your height or weight in Settings and this adjusts automatically.",
                style = TextStyle(
                    fontSize = 11.sp,
                    fontFamily = fontFamilyLight,
                    fontWeight = FontWeight(200),
                    color = primaryBlackLight,
                    textAlign = TextAlign.Center,
                ),
                modifier = Modifier.fillMaxWidth().padding(horizontal = 28.dp)
            )
            Spacer(modifier = Modifier.height(4.dp))
            GoalSourcesLink(onClick = { showSources = true })   // App Store 1.4.1: citations next to the goal
        }
        if (showSources) GoalSourcesDialog(onDismiss = { showSources = false })
        OnboardingIndicator(onboardingNav = 2)
        OnBoardingButtons(getNavigate, getBack)
    }
}


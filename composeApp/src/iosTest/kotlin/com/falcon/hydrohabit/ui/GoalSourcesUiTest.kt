package com.falcon.hydrohabit.ui

import androidx.compose.ui.test.ExperimentalTestApi
import androidx.compose.ui.test.onNodeWithTag
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.performClick
import androidx.compose.ui.test.performScrollTo
import androidx.compose.ui.test.runComposeUiTest
import com.falcon.hydrohabit.features.onboarding.usecase.Gender
import com.falcon.hydrohabit.features.profilescreen.utils.ProfileData
import com.falcon.hydrohabit.home.utils.GlacierScreen
import com.falcon.hydrohabit.onboarding.screens.OnBoardingWaterIntakeResultScreen
import com.falcon.hydrohabit.settings.SettingsScreen
import androidx.compose.ui.unit.dp
import kotlin.test.Test
import kotlin.test.assertEquals

/**
 * App Store rejection of 1.0 (3), guideline 1.4.1: the daily goal needs citations that are easy to find.
 * The sources must be one tap away from every place the goal is shown: the result screen, Home and Settings.
 */
@OptIn(ExperimentalTestApi::class)
class GoalSourcesUiTest {

    private fun androidx.compose.ui.test.ComposeUiTest.assertSourcesShown() {
        onNodeWithTag("goalSourcesDialog").assertExists()
        onNodeWithText("How your daily goal is calculated").assertExists()
        GoalSources.sources.forEach { onNodeWithText(it.url).performScrollTo().assertExists() }
        onNodeWithText(GoalSources.DISCLAIMER).performScrollTo().assertExists()
    }

    @Test
    fun citationsAreRealLinksToTheThreeSources() {
        assertEquals(
            listOf("https://nap.nationalacademies.org/catalog/10925", "https://pubmed.ncbi.nlm.nih.gov/17277604/",
                   "https://pubmed.ncbi.nlm.nih.gov/3657876/"),
            GoalSources.sources.map { it.url })
    }

    @Test
    fun theGoalResultScreenLinksToTheSources() = runComposeUiTest {
        setContent { OnBoardingWaterIntakeResultScreen(onWaterIntake = "2650 ml", getNavigate = {}, getBack = {}) }
        onNodeWithText("How is this calculated? Sources").performClick()
        assertSourcesShown()
        onNodeWithText("Close").performClick()
        onNodeWithTag("goalSourcesDialog").assertDoesNotExist()
    }

    @Test
    fun homeLinksToTheSourcesNextToTheGoal() = runComposeUiTest {
        setContent { GlacierScreen(onWaterTrackingResourceAmount = 750, onTotalWaterTrackingResourceAmount = 2650,
                                   screenWidth = 390.dp, screenHeight = 600.dp) }
        onNodeWithText("How is my goal calculated?").performClick()
        assertSourcesShown()
    }

    @Test
    fun settingsHasARowForTheSources() = runComposeUiTest {
        setContent {
            SettingsScreen(
                profileData = ProfileData(
                    onNotificationChange = true, selectedIntervalIndex = 1, wakeUpHour = 7, wakeUpMinute = 0,
                    bedHour = 23, bedMinute = 0, selectedSoundIndex = 0, customSoundUri = null,
                ),
                heightCm = 170, weightKg = 65, gender = Gender.FEMALE,
                getGenderChange = {}, getNotificationChange = {}, getIntervalChange = {},
                getWakeUpHourChange = { _, _ -> }, getBedHourChange = { _, _ -> }, getSoundChange = {},
                onCustomSoundPicked = {}, getHeightChange = {}, getWeightChange = {},
                healthProviderName = "Apple Health", healthSyncEnabled = false, onHealthSyncChange = {},
            )
        }
        onNodeWithText("How your goal is calculated").performScrollTo().performClick()
        assertSourcesShown()
    }
}

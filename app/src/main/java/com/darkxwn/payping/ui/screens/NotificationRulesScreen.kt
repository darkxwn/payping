package com.darkxwn.payping.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.SegmentedButton
import androidx.compose.material3.SegmentedButtonDefaults
import androidx.compose.material3.SingleChoiceSegmentedButtonRow
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.darkxwn.payping.R
import com.darkxwn.payping.domain.model.AppSettings
import com.darkxwn.payping.domain.model.NotificationDoneActionMode
import com.darkxwn.payping.ui.components.PayPingSubmenuScreen

@Composable
fun NotificationRulesScreen(
    settings: AppSettings,
    onDoneActionModeChange: (NotificationDoneActionMode) -> Unit,
    onNavigateBack: () -> Unit,
    modifier: Modifier = Modifier
) {
    val options = listOf(
        NotificationDoneActionMode.ALWAYS to R.string.notification_done_always,
        NotificationDoneActionMode.DUE_DAY_ONLY to R.string.notification_done_due_day,
        NotificationDoneActionMode.NEVER to R.string.notification_done_never
    )
    val hintRes = when (settings.notificationDoneActionMode) {
        NotificationDoneActionMode.DUE_DAY_ONLY -> R.string.notification_done_due_day_hint
        NotificationDoneActionMode.ALWAYS -> R.string.notification_done_always_hint
        NotificationDoneActionMode.NEVER -> R.string.notification_done_never_hint
    }

    PayPingSubmenuScreen(
        title = stringResource(R.string.settings_notification_rules),
        liquidGlassLevel = settings.liquidGlassLevel,
        onNavigateBack = onNavigateBack,
        modifier = modifier
    ) {
        Column(
            modifier = Modifier.fillMaxWidth(),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Text(
                text = stringResource(R.string.notification_done_button_section),
                style = MaterialTheme.typography.titleSmall,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.primary
            )

            Card(
                colors = CardDefaults.cardColors(
                    containerColor = MaterialTheme.colorScheme.surfaceContainerLow
                )
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(14.dp),
                    verticalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    SingleChoiceSegmentedButtonRow(modifier = Modifier.fillMaxWidth()) {
                        options.forEachIndexed { index, (mode, labelRes) ->
                            SegmentedButton(
                                selected = settings.notificationDoneActionMode == mode,
                                onClick = { onDoneActionModeChange(mode) },
                                shape = SegmentedButtonDefaults.itemShape(
                                    index = index,
                                    count = options.size
                                ),
                                icon = {}
                            ) {
                                Text(
                                    text = stringResource(labelRes),
                                    maxLines = 1,
                                    softWrap = false,
                                    overflow = TextOverflow.Ellipsis,
                                    style = MaterialTheme.typography.labelLarge
                                )
                            }
                        }
                    }

                    Text(
                        text = stringResource(hintRes),
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }
        }
    }
}

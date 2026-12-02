package app.ilo.browser.android.ui

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import app.ilo.browser.android.R

/**
 * The empty-Space home's own bar, as Arc Search's: one glass row with the tab stack and its
 * count on the left and Settings at the right. The dock's other rows stay with the dock, for
 * the spaces that have tabs.
 */
@Composable
fun BottomBar(
    tabCount: Int,
    look: Look,
    onOpenSwitcher: () -> Unit,
    onSettings: () -> Unit,
    modifier: Modifier = Modifier,
) {
    val stackDesc = stringResource(R.string.tab_stack, tabCount)
    val settingsDesc = stringResource(R.string.settings)
    Row(
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically,
        modifier = modifier
            .fillMaxWidth()
            .heightIn(min = Metrics.Dock.tileHeight)
            .background(look.plate, RoundedCornerShape(Metrics.Dock.tileRadius))
            .padding(horizontal = Metrics.Dock.inset),
    ) {
        Box(
            modifier = Modifier
                .size(44.dp)
                .clickable(role = Role.Button, onClick = onOpenSwitcher)
                .semantics { contentDescription = stackDesc },
            contentAlignment = Alignment.Center,
        ) {
            Canvas(Modifier.size(30.dp)) {
                drawTabsGlyph(look.glassText, size.width, size.height)
            }
            Box(
                Modifier
                    .align(Alignment.BottomEnd)
                    .size(18.dp)
                    .background(look.accent, CircleShape),
                contentAlignment = Alignment.Center,
            ) {
                Text(
                    text = "$tabCount",
                    color = Look.Paper,
                    fontSize = 10.sp,
                    fontWeight = FontWeight.SemiBold,
                    maxLines = 1,
                )
            }
        }
        Box(
            modifier = Modifier
                .size(44.dp)
                .clickable(role = Role.Button, onClick = onSettings)
                .semantics { contentDescription = settingsDesc },
            contentAlignment = Alignment.Center,
        ) {
            Icon(Icons.Filled.Settings, null, tint = look.glassText)
        }
    }
}
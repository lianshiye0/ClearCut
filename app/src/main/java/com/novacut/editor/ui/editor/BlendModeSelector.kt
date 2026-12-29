package com.novacut.editor.ui.editor

import com.novacut.editor.ui.theme.ClearCutAccents
import com.novacut.editor.ui.theme.LocalClearCutColors
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AutoFixHigh
import androidx.compose.material.icons.filled.Check
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.pluralStringResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.novacut.editor.R
import com.novacut.editor.model.BlendMode
import com.novacut.editor.ui.localizedName

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun BlendModeSelector(
    currentMode: BlendMode,
    onModeSelected: (BlendMode) -> Unit,
    onClose: () -> Unit,
    modifier: Modifier = Modifier
) {
    val semanticColors = LocalClearCutColors.current
    val sections = blendModeSections()
    val currentSection = sections.firstOrNull { currentMode in it.modes }

    PremiumEditorPanel(
        title = stringResource(R.string.blend_mode_title),
        subtitle = stringResource(R.string.blend_mode_subtitle),
        icon = Icons.Default.AutoFixHigh,
        accent = currentSection?.accent ?: ClearCutAccents.Peach,
        onClose = onClose,
        modifier = modifier,
        scrollable = true,
        closeContentDescription = stringResource(R.string.blend_mode_close_cd)
    ) {
        PremiumPanelCard(accent = currentSection?.accent ?: ClearCutAccents.Peach) {
            Text(
                text = stringResource(R.string.blend_mode_current_title),
                style = MaterialTheme.typography.titleMedium,
                color = semanticColors.text,
                fontWeight = FontWeight.SemiBold
            )
            Text(
                text = blendModeDescription(currentMode),
                style = MaterialTheme.typography.bodyMedium,
                color = semanticColors.subtext
            )
            FlowRow(
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                PremiumPanelPill(
                    text = currentMode.localizedName(),
                    accent = currentSection?.accent ?: ClearCutAccents.Peach
                )
                PremiumPanelPill(
                    text = pluralStringResource(
                        R.plurals.blend_mode_modes_count,
                        sections.sumOf { it.modes.size },
                        sections.sumOf { it.modes.size }
                    ),
                    accent = ClearCutAccents.Sky
                )
                currentSection?.let { section ->
                    PremiumPanelPill(
                        text = section.title,
                        accent = section.accent
                    )
                }
            }
        }

        sections.forEach { section ->
            Spacer(modifier = Modifier.height(12.dp))

            PremiumPanelCard(accent = section.accent) {
                Text(
                    text = section.title,
                    style = MaterialTheme.typography.titleMedium,
                    color = semanticColors.text,
                    fontWeight = FontWeight.SemiBold
                )
                Text(
                    text = section.subtitle,
                    style = MaterialTheme.typography.bodyMedium,
                    color = semanticColors.subtext
                )
                PremiumPanelPill(
                    text = pluralStringResource(
                        R.plurals.blend_mode_modes_count,
                        section.modes.size,
                        section.modes.size
                    ),
                    accent = section.accent
                )

                BoxWithConstraints(modifier = Modifier.fillMaxWidth()) {
                    val isCompactLayout = maxWidth < 420.dp
                    val cardWidth = if (isCompactLayout) {
                        maxWidth
                    } else {
                        ((maxWidth - 10.dp) / 2).coerceAtLeast(0.dp)
                    }
                    FlowRow(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(10.dp),
                        verticalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        section.modes.forEach { mode ->
                            BlendModeOptionCard(
                                mode = mode,
                                selected = mode == currentMode,
                                accent = section.accent,
                                modifier = Modifier.width(cardWidth),
                                onClick = { onModeSelected(mode) }
                            )
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun BlendModeOptionCard(
    mode: BlendMode,
    selected: Boolean,
    accent: androidx.compose.ui.graphics.Color,
    modifier: Modifier = Modifier,
    onClick: () -> Unit
) {
    val semanticColors = LocalClearCutColors.current
    Surface(
        onClick = onClick,
        modifier = modifier,
        color = if (selected) accent.copy(alpha = 0.14f) else semanticColors.panelRaised,
        shape = RoundedCornerShape(12.dp),
        border = BorderStroke(
            1.dp,
            if (selected) accent.copy(alpha = 0.24f) else semanticColors.cardStroke
        )
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .height(92.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column(
                modifier = Modifier
                    .weight(1f)
                    .padding(start = 14.dp, top = 14.dp, bottom = 14.dp),
                verticalArrangement = Arrangement.spacedBy(4.dp)
            ) {
                Text(
                    text = mode.localizedName(),
                    style = MaterialTheme.typography.titleSmall,
                    color = if (selected) accent else semanticColors.text,
                    fontWeight = if (selected) FontWeight.SemiBold else FontWeight.Medium
                )
                Text(
                    text = blendModeShortHint(mode),
                    style = MaterialTheme.typography.bodySmall,
                    color = semanticColors.subtext
                )
            }

            if (selected) {
                androidx.compose.material3.Icon(
                    imageVector = Icons.Default.Check,
                    contentDescription = stringResource(R.string.cd_check_mark),
                    tint = accent,
                    modifier = Modifier.padding(end = 14.dp)
                )
            } else {
                Spacer(modifier = Modifier.width(14.dp))
            }
        }
    }
}

private data class BlendModeSection(
    val title: String,
    val subtitle: String,
    val accent: androidx.compose.ui.graphics.Color,
    val modes: List<BlendMode>
)

@Composable
private fun blendModeSections(): List<BlendModeSection> = listOf(
    BlendModeSection(
        title = stringResource(R.string.blend_sec_foundation_title),
        subtitle = stringResource(R.string.blend_sec_foundation_sub),
        accent = ClearCutAccents.Peach,
        modes = listOf(
            BlendMode.NORMAL,
            BlendMode.MULTIPLY,
            BlendMode.SCREEN,
            BlendMode.OVERLAY
        )
    ),
    BlendModeSection(
        title = stringResource(R.string.blend_sec_light_title),
        subtitle = stringResource(R.string.blend_sec_light_sub),
        accent = ClearCutAccents.Yellow,
        modes = listOf(
            BlendMode.DARKEN,
            BlendMode.LIGHTEN,
            BlendMode.COLOR_DODGE,
            BlendMode.COLOR_BURN,
            BlendMode.ADD,
            BlendMode.SUBTRACT
        )
    ),
    BlendModeSection(
        title = stringResource(R.string.blend_sec_contrast_title),
        subtitle = stringResource(R.string.blend_sec_contrast_sub),
        accent = ClearCutAccents.Mauve,
        modes = listOf(
            BlendMode.HARD_LIGHT,
            BlendMode.SOFT_LIGHT,
            BlendMode.DIFFERENCE,
            BlendMode.EXCLUSION
        )
    ),
    BlendModeSection(
        title = stringResource(R.string.blend_sec_color_title),
        subtitle = stringResource(R.string.blend_sec_color_sub),
        accent = ClearCutAccents.Blue,
        modes = listOf(
            BlendMode.HUE,
            BlendMode.SATURATION_BLEND,
            BlendMode.COLOR,
            BlendMode.LUMINOSITY
        )
    )
)

@Composable
private fun blendModeDescription(mode: BlendMode): String = stringResource(
    when (mode) {
        BlendMode.NORMAL -> R.string.blend_desc_normal
        BlendMode.MULTIPLY -> R.string.blend_desc_multiply
        BlendMode.SCREEN -> R.string.blend_desc_screen
        BlendMode.OVERLAY -> R.string.blend_desc_overlay
        BlendMode.DARKEN -> R.string.blend_desc_darken
        BlendMode.LIGHTEN -> R.string.blend_desc_lighten
        BlendMode.COLOR_DODGE -> R.string.blend_desc_color_dodge
        BlendMode.COLOR_BURN -> R.string.blend_desc_color_burn
        BlendMode.HARD_LIGHT -> R.string.blend_desc_hard_light
        BlendMode.SOFT_LIGHT -> R.string.blend_desc_soft_light
        BlendMode.DIFFERENCE -> R.string.blend_desc_difference
        BlendMode.EXCLUSION -> R.string.blend_desc_exclusion
        BlendMode.HUE -> R.string.blend_desc_hue
        BlendMode.SATURATION_BLEND -> R.string.blend_desc_saturation
        BlendMode.COLOR -> R.string.blend_desc_color
        BlendMode.LUMINOSITY -> R.string.blend_desc_luminosity
        BlendMode.ADD -> R.string.blend_desc_add
        BlendMode.SUBTRACT -> R.string.blend_desc_subtract
    }
)

@Composable
private fun blendModeShortHint(mode: BlendMode): String = stringResource(
    when (mode) {
        BlendMode.NORMAL -> R.string.blend_hint_normal
        BlendMode.MULTIPLY -> R.string.blend_hint_multiply
        BlendMode.SCREEN -> R.string.blend_hint_screen
        BlendMode.OVERLAY -> R.string.blend_hint_overlay
        BlendMode.DARKEN -> R.string.blend_hint_darken
        BlendMode.LIGHTEN -> R.string.blend_hint_lighten
        BlendMode.COLOR_DODGE -> R.string.blend_hint_color_dodge
        BlendMode.COLOR_BURN -> R.string.blend_hint_color_burn
        BlendMode.HARD_LIGHT -> R.string.blend_hint_hard_light
        BlendMode.SOFT_LIGHT -> R.string.blend_hint_soft_light
        BlendMode.DIFFERENCE -> R.string.blend_hint_difference
        BlendMode.EXCLUSION -> R.string.blend_hint_exclusion
        BlendMode.HUE -> R.string.blend_hint_hue
        BlendMode.SATURATION_BLEND -> R.string.blend_hint_saturation
        BlendMode.COLOR -> R.string.blend_hint_color
        BlendMode.LUMINOSITY -> R.string.blend_hint_luminosity
        BlendMode.ADD -> R.string.blend_hint_add
        BlendMode.SUBTRACT -> R.string.blend_hint_subtract
    }
)

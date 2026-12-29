package com.novacut.editor.ui

import android.content.Context
import androidx.compose.runtime.Composable
import androidx.compose.ui.res.stringResource
import com.novacut.editor.R
import com.novacut.editor.engine.CaptionImportEngine
import com.novacut.editor.engine.CaptionTranslationEngine
import com.novacut.editor.engine.NoiseReductionEngine
import com.novacut.editor.engine.PrivacyDashboard
import com.novacut.editor.engine.TtsEngine
import com.novacut.editor.model.AudioEffectType
import com.novacut.editor.model.BlendMode
import com.novacut.editor.model.CaptionAccessibilityPreset
import com.novacut.editor.model.CaptionTemplateType
import com.novacut.editor.model.ClipLabel
import com.novacut.editor.model.EffectCategory
import com.novacut.editor.model.EffectType
import com.novacut.editor.model.GlobalTransitionType
import com.novacut.editor.model.StoryboardCardStatus
import com.novacut.editor.model.SubtitleFormat
import com.novacut.editor.model.TargetSizePreset
import com.novacut.editor.model.TextAnimation
import com.novacut.editor.model.TextTemplateCategory
import com.novacut.editor.model.TransitionEasing
import com.novacut.editor.model.TransitionType
import com.novacut.editor.ui.editor.ScopeType

@Composable
internal fun EffectCategory.localizedName(): String = stringResource(
    when (this) {
        EffectCategory.COLOR -> R.string.effect_cat_color
        EffectCategory.FILTER -> R.string.effect_cat_filter
        EffectCategory.BLUR -> R.string.effect_cat_blur
        EffectCategory.DISTORTION -> R.string.effect_cat_distortion
        EffectCategory.KEYING -> R.string.effect_cat_keying
        EffectCategory.SPEED -> R.string.effect_cat_speed
    }
)

internal fun EffectType.localizedNameRes(): Int = when (this) {
    EffectType.BRIGHTNESS -> R.string.effect_type_brightness
    EffectType.CONTRAST -> R.string.effect_type_contrast
    EffectType.SATURATION -> R.string.effect_type_saturation
    EffectType.TEMPERATURE -> R.string.effect_type_temperature
    EffectType.TINT -> R.string.effect_type_tint
    EffectType.EXPOSURE -> R.string.effect_type_exposure
    EffectType.GAMMA -> R.string.effect_type_gamma
    EffectType.HIGHLIGHTS -> R.string.effect_type_highlights
    EffectType.SHADOWS -> R.string.effect_type_shadows
    EffectType.VIBRANCE -> R.string.effect_type_vibrance
    EffectType.GRAYSCALE -> R.string.effect_type_grayscale
    EffectType.SEPIA -> R.string.effect_type_sepia
    EffectType.INVERT -> R.string.effect_type_invert
    EffectType.POSTERIZE -> R.string.effect_type_posterize
    EffectType.VIGNETTE -> R.string.effect_type_vignette
    EffectType.SHARPEN -> R.string.effect_type_sharpen
    EffectType.FILM_GRAIN -> R.string.effect_type_film_grain
    EffectType.VINTAGE -> R.string.effect_type_vintage
    EffectType.COOL_TONE -> R.string.effect_type_cool_tone
    EffectType.WARM_TONE -> R.string.effect_type_warm_tone
    EffectType.CYBERPUNK -> R.string.effect_type_cyberpunk
    EffectType.NOIR -> R.string.effect_type_noir
    EffectType.VHS_RETRO -> R.string.effect_type_vhs_retro
    EffectType.LIGHT_LEAK -> R.string.effect_type_light_leak
    EffectType.GAUSSIAN_BLUR -> R.string.effect_type_gaussian_blur
    EffectType.RADIAL_BLUR -> R.string.effect_type_radial_blur
    EffectType.MOTION_BLUR -> R.string.effect_type_motion_blur
    EffectType.TILT_SHIFT -> R.string.effect_type_tilt_shift
    EffectType.MOSAIC -> R.string.effect_type_mosaic
    EffectType.TRACKED_MOSAIC -> R.string.effect_type_tracked_mosaic
    EffectType.FISHEYE -> R.string.effect_type_fisheye
    EffectType.MIRROR -> R.string.effect_type_mirror
    EffectType.GLITCH -> R.string.effect_type_glitch
    EffectType.PIXELATE -> R.string.effect_type_pixelate
    EffectType.WAVE -> R.string.effect_type_wave
    EffectType.CHROMATIC_ABERRATION -> R.string.effect_type_chromatic_aberration
    EffectType.CHROMA_KEY -> R.string.effect_type_chroma_key
    EffectType.BG_REMOVAL -> R.string.effect_type_bg_removal
    EffectType.SPEED -> R.string.effect_type_speed
    EffectType.REVERSE -> R.string.effect_type_reverse
}

@Composable
internal fun EffectType.localizedName(): String = stringResource(localizedNameRes())

internal fun EffectType.localizedName(context: Context): String = context.getString(localizedNameRes())

@Composable
internal fun localizedEffectParamLabel(key: String, fallback: String): String {
    val res = when (fallback.lowercase()) {
        "brightness" -> R.string.effect_param_brightness
        "contrast" -> R.string.effect_param_contrast
        "saturation" -> R.string.effect_param_saturation
        "temperature" -> R.string.effect_param_temperature
        "tint" -> R.string.effect_param_tint
        "exposure" -> R.string.effect_param_exposure
        "gamma" -> R.string.effect_param_gamma
        "highlights" -> R.string.effect_param_highlights
        "shadows" -> R.string.effect_param_shadows
        "vibrance" -> R.string.effect_param_vibrance
        "speed" -> R.string.effect_param_speed
        else -> when (key) {
            "value" -> R.string.effect_param_value
            "intensity" -> R.string.effect_param_intensity
            "radius" -> R.string.effect_param_radius
            "strength" -> R.string.effect_param_strength
            "size" -> R.string.effect_param_size
            "similarity" -> R.string.effect_param_similarity
            "smoothness" -> R.string.effect_param_smoothness
            "spill" -> R.string.effect_param_spill
            "threshold" -> R.string.effect_param_threshold
            "feather" -> R.string.effect_param_feather
            "padding" -> R.string.effect_param_padding
            "blur" -> R.string.effect_param_blur
            "focusY" -> R.string.effect_param_focus_y
            "width" -> R.string.effect_param_width
            "amplitude" -> R.string.effect_param_amplitude
            "frequency" -> R.string.effect_param_frequency
            "levels" -> R.string.effect_param_levels
            else -> null
        }
    }
    return if (res != null) stringResource(res) else fallback
}

@Composable
internal fun AudioEffectType.localizedName(): String = stringResource(
    when (this) {
        AudioEffectType.PARAMETRIC_EQ -> R.string.audio_fx_parametric_eq
        AudioEffectType.COMPRESSOR -> R.string.audio_fx_compressor
        AudioEffectType.LIMITER -> R.string.audio_fx_limiter
        AudioEffectType.NOISE_GATE -> R.string.audio_fx_noise_gate
        AudioEffectType.REVERB -> R.string.audio_fx_reverb
        AudioEffectType.DELAY -> R.string.audio_fx_delay
        AudioEffectType.DE_ESSER -> R.string.audio_fx_de_esser
        AudioEffectType.CHORUS -> R.string.audio_fx_chorus
        AudioEffectType.FLANGER -> R.string.audio_fx_flanger
        AudioEffectType.PITCH_SHIFT -> R.string.audio_fx_pitch_shift
        AudioEffectType.NORMALIZER -> R.string.audio_fx_normalizer
        AudioEffectType.HIGH_PASS -> R.string.audio_fx_high_pass
        AudioEffectType.LOW_PASS -> R.string.audio_fx_low_pass
        AudioEffectType.BAND_PASS -> R.string.audio_fx_band_pass
        AudioEffectType.NOTCH -> R.string.audio_fx_notch
    }
)

@Composable
internal fun BlendMode.localizedName(): String = stringResource(
    when (this) {
        BlendMode.NORMAL -> R.string.blend_name_normal
        BlendMode.MULTIPLY -> R.string.blend_name_multiply
        BlendMode.SCREEN -> R.string.blend_name_screen
        BlendMode.OVERLAY -> R.string.blend_name_overlay
        BlendMode.DARKEN -> R.string.blend_name_darken
        BlendMode.LIGHTEN -> R.string.blend_name_lighten
        BlendMode.COLOR_DODGE -> R.string.blend_name_color_dodge
        BlendMode.COLOR_BURN -> R.string.blend_name_color_burn
        BlendMode.HARD_LIGHT -> R.string.blend_name_hard_light
        BlendMode.SOFT_LIGHT -> R.string.blend_name_soft_light
        BlendMode.DIFFERENCE -> R.string.blend_name_difference
        BlendMode.EXCLUSION -> R.string.blend_name_exclusion
        BlendMode.HUE -> R.string.blend_name_hue
        BlendMode.SATURATION_BLEND -> R.string.blend_name_saturation
        BlendMode.COLOR -> R.string.blend_name_color
        BlendMode.LUMINOSITY -> R.string.blend_name_luminosity
        BlendMode.ADD -> R.string.blend_name_add
        BlendMode.SUBTRACT -> R.string.blend_name_subtract
    }
)

@Composable
internal fun ClipLabel.localizedName(): String = stringResource(
    when (this) {
        ClipLabel.NONE -> R.string.clip_label_none
        ClipLabel.RED -> R.string.clip_label_red
        ClipLabel.PEACH -> R.string.clip_label_peach
        ClipLabel.GREEN -> R.string.clip_label_green
        ClipLabel.BLUE -> R.string.clip_label_blue
        ClipLabel.MAUVE -> R.string.clip_label_mauve
        ClipLabel.YELLOW -> R.string.clip_label_yellow
    }
)

@Composable
internal fun TransitionEasing.localizedName(): String = stringResource(
    when (this) {
        TransitionEasing.LINEAR -> R.string.trans_easing_linear
        TransitionEasing.EASE_IN -> R.string.trans_easing_ease_in
        TransitionEasing.EASE_OUT -> R.string.trans_easing_ease_out
        TransitionEasing.EASE_IN_OUT -> R.string.trans_easing_ease_in_out
    }
)

@Composable
internal fun TransitionType.localizedName(): String = stringResource(
    when (this) {
        TransitionType.DISSOLVE -> R.string.trans_type_dissolve
        TransitionType.FADE_BLACK -> R.string.trans_type_fade_black
        TransitionType.FADE_WHITE -> R.string.trans_type_fade_white
        TransitionType.WIPE_LEFT -> R.string.trans_type_wipe_left
        TransitionType.WIPE_RIGHT -> R.string.trans_type_wipe_right
        TransitionType.WIPE_UP -> R.string.trans_type_wipe_up
        TransitionType.WIPE_DOWN -> R.string.trans_type_wipe_down
        TransitionType.SLIDE_LEFT -> R.string.trans_type_slide_left
        TransitionType.SLIDE_RIGHT -> R.string.trans_type_slide_right
        TransitionType.ZOOM_IN -> R.string.trans_type_zoom_in
        TransitionType.ZOOM_OUT -> R.string.trans_type_zoom_out
        TransitionType.SPIN -> R.string.trans_type_spin
        TransitionType.FLIP -> R.string.trans_type_flip
        TransitionType.CUBE -> R.string.trans_type_cube
        TransitionType.RIPPLE -> R.string.trans_type_ripple
        TransitionType.PIXELATE -> R.string.trans_type_pixelate
        TransitionType.DIRECTIONAL_WARP -> R.string.trans_type_directional_warp
        TransitionType.WIND -> R.string.trans_type_wind
        TransitionType.MORPH -> R.string.trans_type_morph
        TransitionType.GLITCH -> R.string.trans_type_glitch
        TransitionType.CIRCLE_OPEN -> R.string.trans_type_circle_open
        TransitionType.CROSS_ZOOM -> R.string.trans_type_cross_zoom
        TransitionType.DREAMY -> R.string.trans_type_dreamy
        TransitionType.HEART -> R.string.trans_type_heart
        TransitionType.SWIRL -> R.string.trans_type_swirl
        TransitionType.DOOR_OPEN -> R.string.trans_type_door_open
        TransitionType.BURN -> R.string.trans_type_burn
        TransitionType.RADIAL_WIPE -> R.string.trans_type_radial_wipe
        TransitionType.MOSAIC_REVEAL -> R.string.trans_type_mosaic_reveal
        TransitionType.BOUNCE -> R.string.trans_type_bounce
        TransitionType.LENS_FLARE -> R.string.trans_type_lens_flare
        TransitionType.PAGE_CURL -> R.string.trans_type_page_curl
        TransitionType.CROSS_WARP -> R.string.trans_type_cross_warp
        TransitionType.ANGULAR -> R.string.trans_type_angular
        TransitionType.KALEIDOSCOPE -> R.string.trans_type_kaleidoscope
        TransitionType.SQUARES_WIRE -> R.string.trans_type_squares_wire
        TransitionType.COLOR_PHASE -> R.string.trans_type_color_phase
    }
)

internal fun GlobalTransitionType.localizedNameRes(): Int = when (this) {
    GlobalTransitionType.FADE_FROM_BLACK -> R.string.global_trans_fade_from_black
    GlobalTransitionType.FADE_TO_BLACK -> R.string.global_trans_fade_to_black
    GlobalTransitionType.FADE_FROM_WHITE -> R.string.global_trans_fade_from_white
    GlobalTransitionType.FADE_TO_WHITE -> R.string.global_trans_fade_to_white
}

internal fun GlobalTransitionType.localizedName(context: Context): String = context.getString(localizedNameRes())

internal fun CaptionTemplateType.localizedNameRes(): Int = when (this) {
    CaptionTemplateType.HIGH_CONTRAST -> R.string.cap_tpl_high_contrast
    CaptionTemplateType.LARGE_TEXT -> R.string.cap_tpl_large_text
    CaptionTemplateType.REDUCED_MOTION -> R.string.cap_tpl_reduced_motion
    CaptionTemplateType.CLASSIC -> R.string.cap_tpl_classic
    CaptionTemplateType.KARAOKE -> R.string.cap_tpl_karaoke
    CaptionTemplateType.WORD_BY_WORD -> R.string.cap_tpl_word_by_word
    CaptionTemplateType.BOUNCE -> R.string.cap_tpl_bounce
    CaptionTemplateType.GLOW -> R.string.cap_tpl_glow
    CaptionTemplateType.OUTLINE -> R.string.cap_tpl_outline
    CaptionTemplateType.SHADOW_POP -> R.string.cap_tpl_shadow_pop
    CaptionTemplateType.GRADIENT -> R.string.cap_tpl_gradient
    CaptionTemplateType.TYPEWRITER -> R.string.cap_tpl_typewriter
    CaptionTemplateType.NEON -> R.string.cap_tpl_neon
    CaptionTemplateType.COMIC -> R.string.cap_tpl_comic
    CaptionTemplateType.MINIMAL -> R.string.cap_tpl_minimal
    CaptionTemplateType.BOLD_CENTER -> R.string.cap_tpl_bold_center
    CaptionTemplateType.LOWER_THIRD -> R.string.cap_tpl_lower_third
    CaptionTemplateType.SUBTITLE -> R.string.cap_tpl_subtitle
}

@Composable
internal fun CaptionTemplateType.localizedName(): String = stringResource(localizedNameRes())

internal fun CaptionTemplateType.localizedName(context: Context): String = context.getString(localizedNameRes())

@Composable
internal fun CaptionAccessibilityPreset.localizedName(): String = stringResource(
    when (this) {
        CaptionAccessibilityPreset.STANDARD -> R.string.cap_acc_standard
        CaptionAccessibilityPreset.WCAG_AA_CONTRAST -> R.string.cap_acc_wcag_aa
        CaptionAccessibilityPreset.LARGE_TEXT -> R.string.cap_acc_large_text
        CaptionAccessibilityPreset.REDUCED_MOTION -> R.string.cap_acc_reduced_motion
    }
)

@Composable
internal fun TextTemplateCategory.localizedName(): String = stringResource(
    when (this) {
        TextTemplateCategory.LOWER_THIRD -> R.string.text_tpl_cat_lower_third
        TextTemplateCategory.TITLE_CARD -> R.string.text_tpl_cat_title_card
        TextTemplateCategory.END_SCREEN -> R.string.text_tpl_cat_end_screen
        TextTemplateCategory.CALL_TO_ACTION -> R.string.text_tpl_cat_cta
        TextTemplateCategory.SOCIAL -> R.string.text_tpl_cat_social
        TextTemplateCategory.MINIMAL -> R.string.text_tpl_cat_minimal
    }
)

@Composable
internal fun TextAnimation.localizedName(): String = stringResource(
    when (this) {
        TextAnimation.NONE -> R.string.text_anim_none
        TextAnimation.FADE -> R.string.text_anim_fade
        TextAnimation.SLIDE_UP -> R.string.text_anim_slide_up
        TextAnimation.SLIDE_DOWN -> R.string.text_anim_slide_down
        TextAnimation.SLIDE_LEFT -> R.string.text_anim_slide_left
        TextAnimation.SLIDE_RIGHT -> R.string.text_anim_slide_right
        TextAnimation.SCALE -> R.string.text_anim_scale
        TextAnimation.TYPEWRITER -> R.string.text_anim_typewriter
        TextAnimation.BOUNCE -> R.string.text_anim_bounce
        TextAnimation.SPIN -> R.string.text_anim_spin
        TextAnimation.BLUR_IN -> R.string.text_anim_blur_in
        TextAnimation.GLITCH -> R.string.text_anim_glitch
        TextAnimation.WAVE -> R.string.text_anim_wave
        TextAnimation.ELASTIC -> R.string.text_anim_elastic
        TextAnimation.FLIP -> R.string.text_anim_flip
    }
)

@Composable
internal fun localizedTextTemplateName(id: String, fallback: String): String {
    val res = when (id) {
        "lt_modern" -> R.string.txt_tpl_lt_modern
        "lt_minimal" -> R.string.txt_tpl_lt_minimal
        "lt_news" -> R.string.txt_tpl_lt_news
        "tc_centered" -> R.string.txt_tpl_tc_centered
        "tc_glitch" -> R.string.txt_tpl_tc_glitch
        "tc_cinematic" -> R.string.txt_tpl_tc_cinematic
        "es_subscribe" -> R.string.txt_tpl_es_subscribe
        "es_thanks" -> R.string.txt_tpl_es_thanks
        "cta_link" -> R.string.txt_tpl_cta_link
        "social_handle" -> R.string.txt_tpl_social_handle
        "meme_impact" -> R.string.txt_tpl_impact_meme
        "reels_hook" -> R.string.txt_tpl_reels_hook
        "pov_meme" -> R.string.txt_tpl_pov_meme
        "neon_glow" -> R.string.txt_tpl_neon_glow
        "word_burst" -> R.string.txt_tpl_word_burst
        "quote" -> R.string.txt_tpl_quote
        "chapter" -> R.string.txt_tpl_chapter
        "anim_lower_third_slide" -> R.string.anim_tpl_lower_third_name
        "anim_promo_countdown" -> R.string.anim_tpl_countdown_name
        "anim_neon_title" -> R.string.anim_tpl_neon_name
        "anim_subscribe" -> R.string.anim_tpl_subscribe_name
        "anim_social_handle" -> R.string.anim_tpl_handle_name
        "anim_end_screen" -> R.string.anim_tpl_outro_name
        "anim_quote" -> R.string.anim_tpl_quote_name
        "anim_cta_link" -> R.string.anim_tpl_link_name
        else -> null
    }
    return if (res != null) stringResource(res) else fallback
}

@Composable
internal fun localizedAnimatedTemplateDesc(id: String, fallback: String): String {
    val res = when (id) {
        "anim_lower_third_slide" -> R.string.anim_tpl_lower_third_desc
        "anim_promo_countdown" -> R.string.anim_tpl_countdown_desc
        "anim_neon_title" -> R.string.anim_tpl_neon_desc
        "anim_subscribe" -> R.string.anim_tpl_subscribe_desc
        "anim_social_handle" -> R.string.anim_tpl_handle_desc
        "anim_end_screen" -> R.string.anim_tpl_outro_desc
        "anim_quote" -> R.string.anim_tpl_quote_desc
        "anim_cta_link" -> R.string.anim_tpl_link_desc
        else -> null
    }
    return if (res != null) stringResource(res) else fallback
}

@Composable
internal fun StoryboardCardStatus.localizedName(): String = stringResource(
    when (this) {
        StoryboardCardStatus.PLANNED -> R.string.storyboard_status_planned
        StoryboardCardStatus.FILMED -> R.string.storyboard_status_filmed
        StoryboardCardStatus.EDITED -> R.string.storyboard_status_edited
    }
)

@Composable
internal fun SubtitleFormat.localizedName(): String = stringResource(
    when (this) {
        SubtitleFormat.SRT -> R.string.sub_fmt_srt
        SubtitleFormat.VTT -> R.string.sub_fmt_vtt
        SubtitleFormat.ASS -> R.string.sub_fmt_ass
    }
)

@Composable
internal fun TargetSizePreset.localizedName(): String = stringResource(
    when (this) {
        TargetSizePreset.DISCORD_8 -> R.string.target_size_discord_8
        TargetSizePreset.DISCORD_25 -> R.string.target_size_discord_25
        TargetSizePreset.DISCORD_100 -> R.string.target_size_discord_100
        TargetSizePreset.GMAIL_25 -> R.string.target_size_gmail_25
        TargetSizePreset.TELEGRAM_50 -> R.string.target_size_telegram_50
        TargetSizePreset.WHATSAPP_16 -> R.string.target_size_whatsapp_16
        TargetSizePreset.TWITTER_512 -> R.string.target_size_twitter_512
    }
)

@Composable
internal fun ScopeType.localizedName(): String = stringResource(
    when (this) {
        ScopeType.HISTOGRAM -> R.string.scope_histogram
        ScopeType.WAVEFORM -> R.string.scope_waveform
        ScopeType.VECTORSCOPE -> R.string.scope_vectorscope
    }
)

@Composable
internal fun TtsEngine.VoiceStyle.localizedName(): String = stringResource(
    when (this) {
        TtsEngine.VoiceStyle.NARRATOR -> R.string.voice_style_narrator
        TtsEngine.VoiceStyle.CASUAL -> R.string.voice_style_casual
        TtsEngine.VoiceStyle.ENERGETIC -> R.string.voice_style_energetic
        TtsEngine.VoiceStyle.DEEP -> R.string.voice_style_deep
        TtsEngine.VoiceStyle.SOFT -> R.string.voice_style_soft
        TtsEngine.VoiceStyle.FAST -> R.string.voice_style_fast
        TtsEngine.VoiceStyle.SLOW -> R.string.voice_style_slow
        TtsEngine.VoiceStyle.DRAMATIC -> R.string.voice_style_dramatic
    }
)

internal fun NoiseReductionEngine.NoiseReductionMode.localizedNameRes(): Int = when (this) {
    NoiseReductionEngine.NoiseReductionMode.OFF -> R.string.nr_mode_off
    NoiseReductionEngine.NoiseReductionMode.LIGHT -> R.string.nr_mode_light
    NoiseReductionEngine.NoiseReductionMode.MODERATE -> R.string.nr_mode_moderate
    NoiseReductionEngine.NoiseReductionMode.AGGRESSIVE -> R.string.nr_mode_aggressive
    NoiseReductionEngine.NoiseReductionMode.SPECTRAL_GATE -> R.string.nr_mode_spectral_gate
}

internal fun NoiseReductionEngine.NoiseReductionMode.localizedName(context: Context): String =
    context.getString(localizedNameRes())

@Composable
internal fun CaptionImportEngine.Failure.localizedName(): String = stringResource(
    when (this) {
        CaptionImportEngine.Failure.OVERSIZED -> R.string.cap_imp_fail_oversized
        CaptionImportEngine.Failure.EMPTY -> R.string.cap_imp_fail_empty
        CaptionImportEngine.Failure.BINARY -> R.string.cap_imp_fail_binary
        CaptionImportEngine.Failure.UNSUPPORTED_ENCODING -> R.string.cap_imp_fail_encoding
        CaptionImportEngine.Failure.INVALID_HEADER -> R.string.cap_imp_fail_header
        CaptionImportEngine.Failure.INVALID_CUES -> R.string.cap_imp_fail_cues
        CaptionImportEngine.Failure.EXCESSIVE_CUES -> R.string.cap_imp_fail_excessive
        CaptionImportEngine.Failure.NO_CUES -> R.string.cap_imp_fail_no_cues
    }
)

@Composable
internal fun CaptionTranslationEngine.LanguagePairQuality.localizedName(): String = stringResource(
    when (this) {
        CaptionTranslationEngine.LanguagePairQuality.EXCELLENT -> R.string.cap_trans_q_excellent
        CaptionTranslationEngine.LanguagePairQuality.GOOD -> R.string.cap_trans_q_good
        CaptionTranslationEngine.LanguagePairQuality.FAIR -> R.string.cap_trans_q_fair
        CaptionTranslationEngine.LanguagePairQuality.EXPERIMENTAL -> R.string.cap_trans_q_experimental
        CaptionTranslationEngine.LanguagePairQuality.UNKNOWN -> R.string.cap_trans_q_unknown
    }
)

@Composable
internal fun PrivacyDashboard.Category.localizedName(): String = stringResource(
    when (this) {
        PrivacyDashboard.Category.PROJECT_CONTENT -> R.string.priv_cat_project_content
        PrivacyDashboard.Category.MEDIA_METADATA -> R.string.priv_cat_media_metadata
        PrivacyDashboard.Category.ML_MODELS -> R.string.priv_cat_ml_models
        PrivacyDashboard.Category.APP_PREFERENCES -> R.string.priv_cat_app_preferences
        PrivacyDashboard.Category.TEMPLATE_LIBRARY -> R.string.priv_cat_template_library
        PrivacyDashboard.Category.SETTINGS_RESET_REPORTS -> R.string.priv_cat_settings_reset_reports
        PrivacyDashboard.Category.DIAGNOSTIC_LOGS -> R.string.priv_cat_diagnostic_logs
        PrivacyDashboard.Category.CRASH_RECORDS -> R.string.priv_cat_crash_records
        PrivacyDashboard.Category.PROCESS_EXIT_HISTORY -> R.string.priv_cat_process_exit_history
        PrivacyDashboard.Category.MEDIAPIPE_METRICS -> R.string.priv_cat_mediapipe_metrics
        PrivacyDashboard.Category.AI_USAGE_LEDGER -> R.string.priv_cat_ai_usage_ledger
        PrivacyDashboard.Category.OPT_IN_TELEMETRY -> R.string.priv_cat_opt_in_telemetry
        PrivacyDashboard.Category.UPDATE_CHECK -> R.string.priv_cat_update_check
    }
)

@Composable
internal fun PrivacyDashboard.StorageLocation.localizedName(): String = stringResource(
    when (this) {
        PrivacyDashboard.StorageLocation.DEVICE_INTERNAL -> R.string.priv_loc_device_internal
        PrivacyDashboard.StorageLocation.DEVICE_SHARED -> R.string.priv_loc_device_shared
        PrivacyDashboard.StorageLocation.CLOUD_ON_DEMAND -> R.string.priv_loc_cloud_on_demand
    }
)

@Composable
internal fun localizedPrivacyControlSummary(entry: PrivacyDashboard.DashboardEntry): String {
    val parts = buildList {
        if (entry.controls.canExport) add(stringResource(R.string.priv_ctrl_export))
        if (entry.controls.canDelete) add(stringResource(R.string.priv_ctrl_delete))
        if (entry.controls.hasOptOut) add(stringResource(R.string.priv_ctrl_opt_out))
    }
    return if (parts.isEmpty()) stringResource(R.string.priv_ctrl_readonly) else parts.joinToString(" · ")
}

@Composable
internal fun localizedCommandCategory(category: String): String = when (category) {
    "Text" -> stringResource(R.string.cmd_cat_text)
    "Edit" -> stringResource(R.string.cmd_cat_edit)
    "Motion" -> stringResource(R.string.cmd_cat_motion)
    "Color" -> stringResource(R.string.cmd_cat_color)
    "AI" -> stringResource(R.string.cmd_cat_ai)
    "Tools" -> stringResource(R.string.cmd_cat_tools)
    "Project" -> stringResource(R.string.cmd_cat_project)
    "Batch" -> stringResource(R.string.cmd_cat_batch)
    else -> category
}

internal fun localizedUndoDescription(context: Context, raw: String): String {
    val exact = when (raw) {
        "Undo" -> R.string.undo_label_undo
        "Redo" -> R.string.undo_label_redo
        "Current" -> R.string.undo_label_current
        "Add clip" -> R.string.undo_act_add_clip
        "Add media sequence" -> R.string.undo_act_add_media_seq
        "Delete clip" -> R.string.undo_act_delete_clip
        "Lift clip" -> R.string.undo_act_lift_clip
        "Duplicate clip" -> R.string.undo_act_duplicate_clip
        "Merge clips" -> R.string.undo_act_merge_clips
        "Split clip" -> R.string.undo_act_split_clip
        "Trim clip" -> R.string.undo_act_trim_clip
        "Change speed" -> R.string.undo_act_change_speed
        "Reorder clip" -> R.string.undo_act_reorder_clip
        "Move clip to track" -> R.string.undo_act_move_clip_track
        "Reverse clip" -> R.string.undo_act_reverse_clip
        "Relink media" -> R.string.undo_act_relink_media
        "Color grade" -> R.string.undo_act_color_grade
        "Apply LUT" -> R.string.undo_act_apply_lut
        "Add effect" -> R.string.undo_act_add_effect
        "Adjust effect" -> R.string.undo_act_adjust_effect
        "Toggle effect" -> R.string.undo_act_toggle_effect
        "Remove effect" -> R.string.undo_act_remove_effect
        "Paste effects" -> R.string.undo_act_paste_effects
        "Set transition" -> R.string.undo_act_set_transition
        "Change transition duration" -> R.string.undo_act_change_trans_dur
        "Change transition easing" -> R.string.undo_act_change_trans_easing
        "Add text" -> R.string.undo_act_add_text
        "Edit text" -> R.string.undo_act_edit_text
        "Remove text" -> R.string.undo_act_remove_text
        "Apply text template" -> R.string.undo_act_apply_text_tpl
        "Add sticker" -> R.string.undo_act_add_sticker
        "Edit sticker" -> R.string.undo_act_edit_sticker
        "Remove sticker" -> R.string.undo_act_remove_sticker
        "Add marker" -> R.string.undo_act_add_marker
        "Delete marker" -> R.string.undo_act_delete_marker
        "Import cut list" -> R.string.undo_act_import_cut_list
        "Change track volume" -> R.string.undo_act_change_track_vol
        "Change track pan" -> R.string.undo_act_change_track_pan
        "Change audio channels" -> R.string.undo_act_change_audio_ch
        "Split audio channels" -> R.string.undo_act_split_audio_ch
        "Toggle track solo" -> R.string.undo_act_toggle_solo
        "Add audio effect" -> R.string.undo_act_add_audio_fx
        "Remove audio effect" -> R.string.undo_act_remove_audio_fx
        "Detect beats" -> R.string.undo_act_detect_beats
        "Normalize audio" -> R.string.undo_act_norm_audio
        "Normalize all clips" -> R.string.undo_act_norm_all
        "Noise reduction" -> R.string.undo_act_noise_reduction
        "Add track" -> R.string.undo_act_add_track
        "Move track" -> R.string.undo_act_move_track
        "Mute range" -> R.string.undo_act_mute_range
        "Edit keyframes" -> R.string.undo_act_edit_kf
        "Add keyframe" -> R.string.undo_act_add_kf
        "Delete keyframe" -> R.string.undo_act_del_kf
        "Effect keyframe" -> R.string.undo_act_fx_kf
        "Speed curve" -> R.string.undo_act_speed_curve
        "Add mask" -> R.string.undo_act_add_mask
        "Delete mask" -> R.string.undo_act_del_mask
        "Draw mask" -> R.string.undo_act_draw_mask
        "Blend mode" -> R.string.undo_act_blend_mode
        "Track blend mode" -> R.string.undo_act_track_blend_mode
        "Add adjustment layer" -> R.string.undo_act_add_adj_layer
        "Add caption" -> R.string.undo_act_add_caption
        "Edit caption" -> R.string.undo_act_edit_caption
        "Remove caption" -> R.string.undo_act_remove_caption
        "Change clip label" -> R.string.undo_act_change_label
        "Import backup" -> R.string.undo_act_import_backup
        "Clear AI usage ledger" -> R.string.undo_act_clear_ai_ledger
        "Speed preset" -> R.string.undo_act_speed_preset
        "Add TTS voice" -> R.string.undo_act_add_tts
        "Import effects" -> R.string.undo_act_import_fx
        "Undo drawing path" -> R.string.undo_act_undo_draw
        "Switch multi-cam angle" -> R.string.undo_act_switch_angle
        "Multi-cam sync" -> R.string.undo_act_multi_cam_sync
        "Slip edit" -> R.string.undo_act_slip_edit
        "Slide edit" -> R.string.undo_act_slide_edit
        "PiP preset" -> R.string.undo_act_pip_preset
        "Flip clip horizontally" -> R.string.undo_act_flip_h
        "Flip clip vertically" -> R.string.undo_act_flip_v
        "Fill frame" -> R.string.undo_act_fill_frame
        "Freeze frame" -> R.string.undo_act_freeze_frame
        "Remove tracked object" -> R.string.undo_act_remove_tracked
        "Add storyboard card" -> R.string.undo_act_add_storyboard
        "Remove storyboard card" -> R.string.undo_act_remove_storyboard
        "Text-based edit" -> R.string.undo_act_text_edit
        "Apply auto-chapters" -> R.string.undo_act_auto_chapters
        "Karaoke captions" -> R.string.undo_act_karaoke
        "AI scene detect" -> R.string.undo_act_ai_scene
        "AI auto captions" -> R.string.undo_act_ai_captions
        "AI speech timing markers" -> R.string.undo_act_ai_speech_markers
        "AI smart crop" -> R.string.undo_act_ai_smart_crop
        "AI auto color" -> R.string.undo_act_ai_auto_color
        "AI denoise" -> R.string.undo_act_ai_denoise
        "AI remove background" -> R.string.undo_act_ai_remove_bg
        "AI background replace" -> R.string.undo_act_ai_replace_bg
        "AI motion track" -> R.string.undo_act_ai_motion_track
        "AI style transfer" -> R.string.undo_act_ai_style_transfer
        "AI face track" -> R.string.undo_act_ai_face_track
        "AI upscale" -> R.string.undo_act_ai_upscale
        "AI object removal" -> R.string.undo_act_ai_object_removal
        "Apply offline stabilization" -> R.string.undo_act_offline_stab
        else -> null
    }
    if (exact != null) return context.getString(exact)

    Regex("^Delete (\\d+) clips$").matchEntire(raw)?.let { m ->
        return context.getString(R.string.undo_act_delete_clips, m.groupValues[1].toInt())
    }
    Regex("^Lift (\\d+) clips$").matchEntire(raw)?.let { m ->
        return context.getString(R.string.undo_act_lift_clips, m.groupValues[1].toInt())
    }
    Regex("^Paste effects to (\\d+) clips$").matchEntire(raw)?.let { m ->
        return context.getString(R.string.undo_act_paste_effects_many, m.groupValues[1].toInt())
    }
    return raw
}

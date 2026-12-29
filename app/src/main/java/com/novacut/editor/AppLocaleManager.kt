package com.novacut.editor

import android.app.Activity
import android.app.LocaleManager
import android.content.Context
import android.content.res.Configuration
import android.os.Build
import android.os.LocaleList
import java.util.Locale

/**
 * In-app language preference helper that works across Android 8–17.
 *
 * - Android 13+ (API 33+): delegates to [LocaleManager] so the choice stays
 *   synchronized with system Settings -> App Languages.
 * - Android 8–12 (API 26–32): persists the BCP-47 tag in SharedPreferences and
 *   wraps the base [Context] in [attachBaseContext].
 */
object AppLocaleManager {
    private const val PREFS_NAME = "clearcut_app_locale"
    private const val KEY_LOCALE_TAG = "locale_tag"

    const val TAG_SYSTEM = ""
    const val TAG_ZH_CN = "zh-CN"
    const val TAG_EN = "en"
    const val TAG_ES = "es"

    val supportedTags: List<String> = listOf(TAG_SYSTEM, TAG_ZH_CN, TAG_EN, TAG_ES)

    fun currentTag(context: Context): String {
        return if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
            val manager = context.getSystemService(LocaleManager::class.java)
            val locales = manager?.applicationLocales
            if (locales == null || locales.isEmpty) {
                TAG_SYSTEM
            } else {
                normalizeTag(locales.toLanguageTags())
            }
        } else {
            val saved = context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)
                .getString(KEY_LOCALE_TAG, TAG_SYSTEM)
                .orEmpty()
            normalizeTag(saved)
        }
    }

    fun setTag(context: Context, tag: String) {
        val normalized = normalizeTag(tag)
        context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)
            .edit()
            .putString(KEY_LOCALE_TAG, normalized)
            .apply()

        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
            val manager = context.getSystemService(LocaleManager::class.java)
            manager?.applicationLocales = if (normalized.isEmpty()) {
                LocaleList.getEmptyLocaleList()
            } else {
                LocaleList.forLanguageTags(normalized)
            }
        } else {
            applyDefaultLocale(normalized)
            if (context is Activity) {
                context.recreate()
            }
        }
    }

    fun wrapContext(base: Context): Context {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
            return base
        }
        val tag = base.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)
            .getString(KEY_LOCALE_TAG, TAG_SYSTEM)
            .orEmpty()
            .let(::normalizeTag)
        if (tag.isEmpty()) return base
        val locale = Locale.forLanguageTag(tag)
        Locale.setDefault(locale)
        val config = Configuration(base.resources.configuration)
        config.setLocale(locale)
        config.setLayoutDirection(locale)
        return base.createConfigurationContext(config)
    }

    private fun applyDefaultLocale(tag: String) {
        val locale = if (tag.isEmpty()) LocaleList.getAdjustedDefault()[0] else Locale.forLanguageTag(tag)
        Locale.setDefault(locale)
    }

    private fun normalizeTag(raw: String): String {
        val primary = raw.substringBefore(',').trim()
        return when {
            primary.isEmpty() -> TAG_SYSTEM
            primary.startsWith("zh", ignoreCase = true) -> TAG_ZH_CN
            primary.startsWith("es", ignoreCase = true) -> TAG_ES
            primary.startsWith("en", ignoreCase = true) -> TAG_EN
            else -> TAG_SYSTEM
        }
    }
}

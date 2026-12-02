package app.ilo.browser.android.browser

import android.content.Intent
import android.speech.RecognizerIntent

/** One voice search: the intent the phone's own recognizer takes, and the words it hands back,
 * as Arc's mic asks the system without any permission of the app's own. */
object VoiceSearch {
    /** The recognizer's own ask, free-form words for the field. */
    fun intent(): Intent = Intent(RecognizerIntent.ACTION_RECOGNIZE_SPEECH).apply {
        putExtra(RecognizerIntent.EXTRA_LANGUAGE_MODEL, RecognizerIntent.LANGUAGE_MODEL_FREE_FORM)
        putExtra(RecognizerIntent.EXTRA_PARTIAL_RESULTS, false)
    }

    /** The first thing the recognizer heard, or null when it heard nothing or was cancelled. */
    fun wordsOf(result: androidx.activity.result.ActivityResult): String? =
        if (result.resultCode != android.app.Activity.RESULT_OK) null
        else result.data
            ?.getStringArrayListExtra(RecognizerIntent.EXTRA_RESULTS)
            ?.firstOrNull()
            ?.trim()
            ?.ifEmpty { null }
}
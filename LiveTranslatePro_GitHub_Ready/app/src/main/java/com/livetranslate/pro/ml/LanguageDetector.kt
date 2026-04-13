
package com.livetranslate.pro.ml

import com.google.mlkit.nl.languageid.LanguageIdentification

class LanguageDetector {
    private val client = LanguageIdentification.getClient()

    fun detect(text: String, callback: (String) -> Unit) {
        client.identifyLanguage(text)
            .addOnSuccessListener { callback(it) }
    }
}

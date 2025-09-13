package no.knowledge.fredag.fredag_kmp

import androidx.compose.ui.ExperimentalComposeUiApi
import androidx.compose.ui.window.ComposeViewport
import kotlinx.browser.document

@OptIn(ExperimentalComposeUiApi::class)
fun main() {
    // ComposeViewport(document.body!!) {
    ComposeViewport(viewportContainerId = "composeApplication") {
        App()
    }
}
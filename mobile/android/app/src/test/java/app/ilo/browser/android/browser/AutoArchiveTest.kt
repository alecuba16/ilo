package app.ilo.browser.android.browser

import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class AutoArchiveTest {
    private val day = 24L * 60 * 60 * 1000

    @Test
    fun aTabQuietForTwoWeeksArchives() {
        val now = 100L * day
        assertTrue(shouldAutoArchive(now, now - 14 * day))
    }

    @Test
    fun aTabSeenYesterdayStays() {
        val now = 100L * day
        assertFalse(shouldAutoArchive(now, now - day))
    }

    @Test
    fun theCutoffDayItselfStays() {
        val now = 100L * day
        assertFalse(shouldAutoArchive(now, now - 13 * day))
    }

    @Test
    fun aLongerWindowKeepsMore() {
        val now = 100L * day
        assertFalse(shouldAutoArchive(now, now - 20 * day, days = 30))
        assertTrue(shouldAutoArchive(now, now - 31 * day, days = 30))
    }

    @Test
    fun lastAccessAtSurvivesARelaunch() {
        val dir = kotlin.io.path.createTempDirectory("ilo-test").toFile()
        val first = BrowserState(dir)
        val tab = first.newTab("https://example.com")
        val stamp = tab.lastAccessAt - 20 * day
        first.update(tab.copy(lastAccessAt = stamp))
        val second = BrowserState(dir)
        org.junit.Assert.assertEquals(stamp, second.tabs.value.first().lastAccessAt)
    }
}

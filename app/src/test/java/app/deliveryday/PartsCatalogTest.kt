package app.deliveryday

import org.junit.Assert.assertEquals
import org.junit.Assert.assertNull
import org.junit.Test

class PartsCatalogTest {
    @Test
    fun explicitCatalogAnswerDeterminesAvailability() {
        assertEquals(true, parsePartsCatalogAvailability(200, """{"success":true}"""))
        assertEquals(false, parsePartsCatalogAvailability(400, unavailable))
    }

    @Test
    fun unrelatedFailuresLeaveAvailabilityUnknown() {
        assertNull(parsePartsCatalogAvailability(403, unavailable))
        assertNull(parsePartsCatalogAvailability(400, """{"success":false,"message":"Invalid VIN"}"""))
        assertNull(parsePartsCatalogAvailability(200, "<html>"))
    }

    private val unavailable = """{"success":false,"message":"Catalog not available for this VIN"}"""
}

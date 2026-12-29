package com.dogechat.android.noise

import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Test
import java.security.MessageDigest

class NoisePeerIdentityTest {
    @Test
    fun `derivePeerID is first eight bytes of SHA-256 as lowercase hex`() {
        val key = ByteArray(32) { 0x11 }
        val expected = MessageDigest.getInstance("SHA-256")
            .digest(key)
            .take(8)
            .joinToString("") { "%02x".format(it) }

        assertEquals(expected, NoisePeerIdentity.derivePeerID(key))
        assertTrue(NoisePeerIdentity.matchesClaimedPeerID(expected, key))
        assertFalse(NoisePeerIdentity.matchesClaimedPeerID(expected.uppercase(), key))
        assertFalse(NoisePeerIdentity.matchesClaimedPeerID("not-a-wire-id", key))
        assertFalse(NoisePeerIdentity.matchesClaimedPeerID(expected, ByteArray(31)))
        assertNull(NoisePeerIdentity.derivePeerID(ByteArray(31)))
    }
}

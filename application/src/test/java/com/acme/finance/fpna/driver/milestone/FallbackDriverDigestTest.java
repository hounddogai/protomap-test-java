package com.acme.finance.fpna.driver.milestone;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class FallbackDriverDigestTest {
    @Test
    void startsInRequested() {
        FallbackDriverDigest item = FallbackDriverDigests.newFallbackDriverDigest("code-107", "name-705");
        assertEquals(FallbackDriverDigestStatus.REQUESTED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToRevoked() {
        FallbackDriverDigest item = FallbackDriverDigests.newFallbackDriverDigest("code-107", "name-705");
        try {
            item.moveTo(FallbackDriverDigestStatus.REVOKED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(FallbackDriverDigestStatus.REVOKED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromExpired() {
        FallbackDriverDigest item = FallbackDriverDigests.newFallbackDriverDigest("code-107", "name-705");
        item.setStatus(FallbackDriverDigestStatus.EXPIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(FallbackDriverDigestStatus.REQUESTED), "move");
    }
}

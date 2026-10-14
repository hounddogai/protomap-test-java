package com.acme.finance.regreport.validation.digest;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class LegacyValidationDigestTest {
    @Test
    void startsInIdle() {
        LegacyValidationDigest item = LegacyValidationDigests.newLegacyValidationDigest("code-733", "title-80");
        assertEquals(LegacyValidationDigestStatus.IDLE, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToReady() {
        LegacyValidationDigest item = LegacyValidationDigests.newLegacyValidationDigest("code-733", "title-80");
        try {
            item.moveTo(LegacyValidationDigestStatus.READY);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(LegacyValidationDigestStatus.READY, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromStopped() {
        LegacyValidationDigest item = LegacyValidationDigests.newLegacyValidationDigest("code-733", "title-80");
        item.setStatus(LegacyValidationDigestStatus.STOPPED);
        assertThrows(RuntimeException.class, () -> item.moveTo(LegacyValidationDigestStatus.IDLE), "move");
    }
}

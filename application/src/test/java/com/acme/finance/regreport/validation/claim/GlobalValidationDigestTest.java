package com.acme.finance.regreport.validation.claim;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class GlobalValidationDigestTest {
    @Test
    void startsInIdle() {
        GlobalValidationDigest item = GlobalValidationDigests.newGlobalValidationDigest("code-141", "name-551");
        assertEquals(GlobalValidationDigestStatus.IDLE, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToReady() {
        GlobalValidationDigest item = GlobalValidationDigests.newGlobalValidationDigest("code-141", "name-551");
        try {
            item.moveTo(GlobalValidationDigestStatus.READY);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(GlobalValidationDigestStatus.READY, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromStopped() {
        GlobalValidationDigest item = GlobalValidationDigests.newGlobalValidationDigest("code-141", "name-551");
        item.setStatus(GlobalValidationDigestStatus.STOPPED);
        assertThrows(RuntimeException.class, () -> item.moveTo(GlobalValidationDigestStatus.IDLE), "move");
    }
}

package com.acme.finance.credit.covenant.template;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ManualCovenantDigestTest {
    @Test
    void startsInIdle() {
        ManualCovenantDigest item = ManualCovenantDigests.newManualCovenantDigest("code-38", "name-419");
        assertEquals(ManualCovenantDigestStatus.IDLE, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToReady() {
        ManualCovenantDigest item = ManualCovenantDigests.newManualCovenantDigest("code-38", "name-419");
        try {
            item.moveTo(ManualCovenantDigestStatus.READY);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(ManualCovenantDigestStatus.READY, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromStopped() {
        ManualCovenantDigest item = ManualCovenantDigests.newManualCovenantDigest("code-38", "name-419");
        item.setStatus(ManualCovenantDigestStatus.STOPPED);
        assertThrows(RuntimeException.class, () -> item.moveTo(ManualCovenantDigestStatus.IDLE), "move");
    }
}

package com.acme.finance.closeops.accrual.accrualassignment;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ManualAccrualDigestTest {
    @Test
    void startsInIdle() {
        ManualAccrualDigest item = ManualAccrualDigests.newManualAccrualDigest("code-981", "name-683");
        assertEquals(ManualAccrualDigestStatus.IDLE, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToReady() {
        ManualAccrualDigest item = ManualAccrualDigests.newManualAccrualDigest("code-981", "name-683");
        try {
            item.moveTo(ManualAccrualDigestStatus.READY);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(ManualAccrualDigestStatus.READY, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromStopped() {
        ManualAccrualDigest item = ManualAccrualDigests.newManualAccrualDigest("code-981", "name-683");
        item.setStatus(ManualAccrualDigestStatus.STOPPED);
        assertThrows(RuntimeException.class, () -> item.moveTo(ManualAccrualDigestStatus.IDLE), "move");
    }
}

package com.acme.finance.closeops.accrual.estimate;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class AccrualDigestTest {
    @Test
    void startsInNew() {
        AccrualDigest item = AccrualDigests.newAccrualDigest("code-334", "name-806");
        assertEquals(AccrualDigestStatus.NEW, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToRunning() {
        AccrualDigest item = AccrualDigests.newAccrualDigest("code-334", "name-806");
        try {
            item.moveTo(AccrualDigestStatus.RUNNING);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(AccrualDigestStatus.RUNNING, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromFailed() {
        AccrualDigest item = AccrualDigests.newAccrualDigest("code-334", "name-806");
        item.setStatus(AccrualDigestStatus.FAILED);
        assertThrows(RuntimeException.class, () -> item.moveTo(AccrualDigestStatus.NEW), "move");
    }
}

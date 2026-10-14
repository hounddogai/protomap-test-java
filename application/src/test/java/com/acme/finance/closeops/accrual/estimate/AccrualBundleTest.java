package com.acme.finance.closeops.accrual.estimate;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class AccrualBundleTest {
    @Test
    void startsInNew() {
        AccrualBundle item = AccrualBundles.newAccrualBundle("code-576", "title-75");
        assertEquals(AccrualBundleStatus.NEW, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToQueued() {
        AccrualBundle item = AccrualBundles.newAccrualBundle("code-576", "title-75");
        try {
            item.moveTo(AccrualBundleStatus.QUEUED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(AccrualBundleStatus.QUEUED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromFailed() {
        AccrualBundle item = AccrualBundles.newAccrualBundle("code-576", "title-75");
        item.setStatus(AccrualBundleStatus.FAILED);
        assertThrows(RuntimeException.class, () -> item.moveTo(AccrualBundleStatus.NEW), "move");
    }
}

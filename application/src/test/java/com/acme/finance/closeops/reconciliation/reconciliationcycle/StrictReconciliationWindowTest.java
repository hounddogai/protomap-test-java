package com.acme.finance.closeops.reconciliation.reconciliationcycle;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class StrictReconciliationWindowTest {
    @Test
    void startsInIdle() {
        StrictReconciliationWindow item = StrictReconciliationWindows.newStrictReconciliationWindow("code-452", "title-702");
        assertEquals(StrictReconciliationWindowStatus.IDLE, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToReady() {
        StrictReconciliationWindow item = StrictReconciliationWindows.newStrictReconciliationWindow("code-452", "title-702");
        try {
            item.moveTo(StrictReconciliationWindowStatus.READY);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(StrictReconciliationWindowStatus.READY, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromStopped() {
        StrictReconciliationWindow item = StrictReconciliationWindows.newStrictReconciliationWindow("code-452", "title-702");
        item.setStatus(StrictReconciliationWindowStatus.STOPPED);
        assertThrows(RuntimeException.class, () -> item.moveTo(StrictReconciliationWindowStatus.IDLE), "move");
    }
}

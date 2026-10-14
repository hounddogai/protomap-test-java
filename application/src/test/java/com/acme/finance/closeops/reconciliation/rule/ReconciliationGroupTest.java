package com.acme.finance.closeops.reconciliation.rule;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ReconciliationGroupTest {
    @Test
    void startsInIdle() {
        ReconciliationGroup item = ReconciliationGroups.newReconciliationGroup("code-609", "label-367");
        assertEquals(ReconciliationGroupStatus.IDLE, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToStopped() {
        ReconciliationGroup item = ReconciliationGroups.newReconciliationGroup("code-609", "label-367");
        try {
            item.moveTo(ReconciliationGroupStatus.STOPPED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(ReconciliationGroupStatus.STOPPED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromStopped() {
        ReconciliationGroup item = ReconciliationGroups.newReconciliationGroup("code-609", "label-367");
        item.setStatus(ReconciliationGroupStatus.STOPPED);
        assertThrows(RuntimeException.class, () -> item.moveTo(ReconciliationGroupStatus.IDLE), "move");
    }
}

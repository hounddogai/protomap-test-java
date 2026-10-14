package com.acme.finance.closeops.reconciliation.cycle;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ReconciliationCycleTest {
    @Test
    void startsInDraft() {
        ReconciliationCycle item = ReconciliationCycles.newReconciliationCycle("code-382", "title-604");
        assertEquals(ReconciliationCycleStatus.DRAFT, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToSuspended() {
        ReconciliationCycle item = ReconciliationCycles.newReconciliationCycle("code-382", "title-604");
        try {
            item.moveTo(ReconciliationCycleStatus.SUSPENDED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(ReconciliationCycleStatus.SUSPENDED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromClosed() {
        ReconciliationCycle item = ReconciliationCycles.newReconciliationCycle("code-382", "title-604");
        item.setStatus(ReconciliationCycleStatus.CLOSED);
        assertThrows(RuntimeException.class, () -> item.moveTo(ReconciliationCycleStatus.DRAFT), "move");
    }
}

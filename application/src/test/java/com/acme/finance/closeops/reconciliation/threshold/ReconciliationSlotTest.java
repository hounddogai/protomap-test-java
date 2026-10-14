package com.acme.finance.closeops.reconciliation.threshold;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ReconciliationSlotTest {
    @Test
    void startsInProposed() {
        ReconciliationSlot item = ReconciliationSlots.newReconciliationSlot("code-459", "title-413");
        assertEquals(ReconciliationSlotStatus.PROPOSED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToWithdrawn() {
        ReconciliationSlot item = ReconciliationSlots.newReconciliationSlot("code-459", "title-413");
        try {
            item.moveTo(ReconciliationSlotStatus.WITHDRAWN);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(ReconciliationSlotStatus.WITHDRAWN, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromWithdrawn() {
        ReconciliationSlot item = ReconciliationSlots.newReconciliationSlot("code-459", "title-413");
        item.setStatus(ReconciliationSlotStatus.WITHDRAWN);
        assertThrows(RuntimeException.class, () -> item.moveTo(ReconciliationSlotStatus.PROPOSED), "move");
    }
}

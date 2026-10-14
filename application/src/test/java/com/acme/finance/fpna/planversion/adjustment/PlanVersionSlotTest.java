package com.acme.finance.fpna.planversion.adjustment;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PlanVersionSlotTest {
    @Test
    void startsInDraft() {
        PlanVersionSlot item = PlanVersionSlots.newPlanVersionSlot("code-582", "label-362");
        assertEquals(PlanVersionSlotStatus.DRAFT, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToSuspended() {
        PlanVersionSlot item = PlanVersionSlots.newPlanVersionSlot("code-582", "label-362");
        try {
            item.moveTo(PlanVersionSlotStatus.SUSPENDED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(PlanVersionSlotStatus.SUSPENDED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromClosed() {
        PlanVersionSlot item = PlanVersionSlots.newPlanVersionSlot("code-582", "label-362");
        item.setStatus(PlanVersionSlotStatus.CLOSED);
        assertThrows(RuntimeException.class, () -> item.moveTo(PlanVersionSlotStatus.DRAFT), "move");
    }
}

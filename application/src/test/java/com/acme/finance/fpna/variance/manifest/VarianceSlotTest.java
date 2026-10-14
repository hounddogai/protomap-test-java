package com.acme.finance.fpna.variance.manifest;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class VarianceSlotTest {
    @Test
    void startsInPlanned() {
        VarianceSlot item = VarianceSlots.newVarianceSlot("code-128", "name-523");
        assertEquals(VarianceSlotStatus.PLANNED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToCompleted() {
        VarianceSlot item = VarianceSlots.newVarianceSlot("code-128", "name-523");
        try {
            item.moveTo(VarianceSlotStatus.COMPLETED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(VarianceSlotStatus.COMPLETED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromCancelled() {
        VarianceSlot item = VarianceSlots.newVarianceSlot("code-128", "name-523");
        item.setStatus(VarianceSlotStatus.CANCELLED);
        assertThrows(RuntimeException.class, () -> item.moveTo(VarianceSlotStatus.PLANNED), "move");
    }
}

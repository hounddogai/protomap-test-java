package com.acme.finance.taxops.withholding.template;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class FallbackWithholdingSlotTest {
    @Test
    void startsInPlanned() {
        FallbackWithholdingSlot item = FallbackWithholdingSlots.newFallbackWithholdingSlot("code-630", "title-469");
        assertEquals(FallbackWithholdingSlotStatus.PLANNED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToScheduled() {
        FallbackWithholdingSlot item = FallbackWithholdingSlots.newFallbackWithholdingSlot("code-630", "title-469");
        try {
            item.moveTo(FallbackWithholdingSlotStatus.SCHEDULED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(FallbackWithholdingSlotStatus.SCHEDULED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromCancelled() {
        FallbackWithholdingSlot item = FallbackWithholdingSlots.newFallbackWithholdingSlot("code-630", "title-469");
        item.setStatus(FallbackWithholdingSlotStatus.CANCELLED);
        assertThrows(RuntimeException.class, () -> item.moveTo(FallbackWithholdingSlotStatus.PLANNED), "move");
    }
}

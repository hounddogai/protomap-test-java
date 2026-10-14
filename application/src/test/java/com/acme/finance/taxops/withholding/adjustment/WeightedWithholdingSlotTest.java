package com.acme.finance.taxops.withholding.adjustment;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class WeightedWithholdingSlotTest {
    @Test
    void startsInOpen() {
        WeightedWithholdingSlot item = WeightedWithholdingSlots.newWeightedWithholdingSlot("code-860", "title-415");
        assertEquals(WeightedWithholdingSlotStatus.OPEN, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToInReview() {
        WeightedWithholdingSlot item = WeightedWithholdingSlots.newWeightedWithholdingSlot("code-860", "title-415");
        try {
            item.moveTo(WeightedWithholdingSlotStatus.IN_REVIEW);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(WeightedWithholdingSlotStatus.IN_REVIEW, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromArchived() {
        WeightedWithholdingSlot item = WeightedWithholdingSlots.newWeightedWithholdingSlot("code-860", "title-415");
        item.setStatus(WeightedWithholdingSlotStatus.ARCHIVED);
        assertThrows(RuntimeException.class, () -> item.moveTo(WeightedWithholdingSlotStatus.OPEN), "move");
    }
}

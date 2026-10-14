package com.acme.finance.investor.distribution.slot;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class DistributionSlotTest {
    @Test
    void startsInOpen() {
        DistributionSlot item = DistributionSlots.newDistributionSlot("code-454", "label-445");
        assertEquals(DistributionSlotStatus.OPEN, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToInReview() {
        DistributionSlot item = DistributionSlots.newDistributionSlot("code-454", "label-445");
        try {
            item.moveTo(DistributionSlotStatus.IN_REVIEW);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(DistributionSlotStatus.IN_REVIEW, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromArchived() {
        DistributionSlot item = DistributionSlots.newDistributionSlot("code-454", "label-445");
        item.setStatus(DistributionSlotStatus.ARCHIVED);
        assertThrows(RuntimeException.class, () -> item.moveTo(DistributionSlotStatus.OPEN), "move");
    }
}

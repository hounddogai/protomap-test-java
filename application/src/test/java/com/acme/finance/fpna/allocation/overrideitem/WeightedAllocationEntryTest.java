package com.acme.finance.fpna.allocation.overrideitem;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class WeightedAllocationEntryTest {
    @Test
    void startsInOpen() {
        WeightedAllocationEntry item = WeightedAllocationEntries.newWeightedAllocationEntry("code-892", "title-421");
        assertEquals(WeightedAllocationEntryStatus.OPEN, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToInReview() {
        WeightedAllocationEntry item = WeightedAllocationEntries.newWeightedAllocationEntry("code-892", "title-421");
        try {
            item.moveTo(WeightedAllocationEntryStatus.IN_REVIEW);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(WeightedAllocationEntryStatus.IN_REVIEW, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromArchived() {
        WeightedAllocationEntry item = WeightedAllocationEntries.newWeightedAllocationEntry("code-892", "title-421");
        item.setStatus(WeightedAllocationEntryStatus.ARCHIVED);
        assertThrows(RuntimeException.class, () -> item.moveTo(WeightedAllocationEntryStatus.OPEN), "move");
    }
}

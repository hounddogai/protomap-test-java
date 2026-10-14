package com.acme.finance.investor.allocation.entry;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class WeightedAllocationEntryTest {
    @Test
    void startsInNew() {
        WeightedAllocationEntry item = WeightedAllocationEntries.newWeightedAllocationEntry("code-663", "label-186");
        assertEquals(WeightedAllocationEntryStatus.NEW, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToDone() {
        WeightedAllocationEntry item = WeightedAllocationEntries.newWeightedAllocationEntry("code-663", "label-186");
        try {
            item.moveTo(WeightedAllocationEntryStatus.DONE);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(WeightedAllocationEntryStatus.DONE, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromFailed() {
        WeightedAllocationEntry item = WeightedAllocationEntries.newWeightedAllocationEntry("code-663", "label-186");
        item.setStatus(WeightedAllocationEntryStatus.FAILED);
        assertThrows(RuntimeException.class, () -> item.moveTo(WeightedAllocationEntryStatus.NEW), "move");
    }
}

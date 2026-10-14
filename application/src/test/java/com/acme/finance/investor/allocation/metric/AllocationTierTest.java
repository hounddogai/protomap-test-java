package com.acme.finance.investor.allocation.metric;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class AllocationTierTest {
    @Test
    void startsInOpen() {
        AllocationTier item = AllocationTiers.newAllocationTier("code-827", "label-63");
        assertEquals(AllocationTierStatus.OPEN, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToReopened() {
        AllocationTier item = AllocationTiers.newAllocationTier("code-827", "label-63");
        try {
            item.moveTo(AllocationTierStatus.REOPENED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(AllocationTierStatus.REOPENED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromArchived() {
        AllocationTier item = AllocationTiers.newAllocationTier("code-827", "label-63");
        item.setStatus(AllocationTierStatus.ARCHIVED);
        assertThrows(RuntimeException.class, () -> item.moveTo(AllocationTierStatus.OPEN), "move");
    }
}

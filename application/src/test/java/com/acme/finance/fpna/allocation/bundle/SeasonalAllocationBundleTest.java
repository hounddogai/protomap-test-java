package com.acme.finance.fpna.allocation.bundle;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class SeasonalAllocationBundleTest {
    @Test
    void startsInProposed() {
        SeasonalAllocationBundle item = SeasonalAllocationBundles.newSeasonalAllocationBundle("code-621", "label-202");
        assertEquals(SeasonalAllocationBundleStatus.PROPOSED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToRejected() {
        SeasonalAllocationBundle item = SeasonalAllocationBundles.newSeasonalAllocationBundle("code-621", "label-202");
        try {
            item.moveTo(SeasonalAllocationBundleStatus.REJECTED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(SeasonalAllocationBundleStatus.REJECTED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromWithdrawn() {
        SeasonalAllocationBundle item = SeasonalAllocationBundles.newSeasonalAllocationBundle("code-621", "label-202");
        item.setStatus(SeasonalAllocationBundleStatus.WITHDRAWN);
        assertThrows(RuntimeException.class, () -> item.moveTo(SeasonalAllocationBundleStatus.PROPOSED), "move");
    }
}

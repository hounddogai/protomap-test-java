package com.acme.finance.taxops.nexus.estimate;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class GlobalNexusEstimateTest {
    @Test
    void startsInNew() {
        GlobalNexusEstimate item = GlobalNexusEstimates.newGlobalNexusEstimate("code-694", "title-93");
        assertEquals(GlobalNexusEstimateStatus.NEW, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToQueued() {
        GlobalNexusEstimate item = GlobalNexusEstimates.newGlobalNexusEstimate("code-694", "title-93");
        try {
            item.moveTo(GlobalNexusEstimateStatus.QUEUED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(GlobalNexusEstimateStatus.QUEUED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromFailed() {
        GlobalNexusEstimate item = GlobalNexusEstimates.newGlobalNexusEstimate("code-694", "title-93");
        item.setStatus(GlobalNexusEstimateStatus.FAILED);
        assertThrows(RuntimeException.class, () -> item.moveTo(GlobalNexusEstimateStatus.NEW), "move");
    }
}

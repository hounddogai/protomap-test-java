package com.acme.finance.taxops.nexus.checkpoint;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class TieredNexusEstimateTest {
    @Test
    void startsInCreated() {
        TieredNexusEstimate item = TieredNexusEstimates.newTieredNexusEstimate("code-915", "name-248");
        assertEquals(TieredNexusEstimateStatus.CREATED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToRetired() {
        TieredNexusEstimate item = TieredNexusEstimates.newTieredNexusEstimate("code-915", "name-248");
        try {
            item.moveTo(TieredNexusEstimateStatus.RETIRED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(TieredNexusEstimateStatus.RETIRED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromRetired() {
        TieredNexusEstimate item = TieredNexusEstimates.newTieredNexusEstimate("code-915", "name-248");
        item.setStatus(TieredNexusEstimateStatus.RETIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(TieredNexusEstimateStatus.CREATED), "move");
    }
}

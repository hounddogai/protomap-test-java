package com.acme.finance.taxops.nexus.nexusestimate;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class SeasonalNexusEstimateTest {
    @Test
    void startsInCreated() {
        SeasonalNexusEstimate item = SeasonalNexusEstimates.newSeasonalNexusEstimate("code-60", "label-123");
        assertEquals(SeasonalNexusEstimateStatus.CREATED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToPublished() {
        SeasonalNexusEstimate item = SeasonalNexusEstimates.newSeasonalNexusEstimate("code-60", "label-123");
        try {
            item.moveTo(SeasonalNexusEstimateStatus.PUBLISHED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(SeasonalNexusEstimateStatus.PUBLISHED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromRetired() {
        SeasonalNexusEstimate item = SeasonalNexusEstimates.newSeasonalNexusEstimate("code-60", "label-123");
        item.setStatus(SeasonalNexusEstimateStatus.RETIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(SeasonalNexusEstimateStatus.CREATED), "move");
    }
}

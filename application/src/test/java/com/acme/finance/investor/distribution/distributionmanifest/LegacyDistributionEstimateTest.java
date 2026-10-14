package com.acme.finance.investor.distribution.distributionmanifest;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class LegacyDistributionEstimateTest {
    @Test
    void startsInCreated() {
        LegacyDistributionEstimate item = LegacyDistributionEstimates.newLegacyDistributionEstimate("code-841", "name-535");
        assertEquals(LegacyDistributionEstimateStatus.CREATED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToValidated() {
        LegacyDistributionEstimate item = LegacyDistributionEstimates.newLegacyDistributionEstimate("code-841", "name-535");
        try {
            item.moveTo(LegacyDistributionEstimateStatus.VALIDATED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(LegacyDistributionEstimateStatus.VALIDATED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromRetired() {
        LegacyDistributionEstimate item = LegacyDistributionEstimates.newLegacyDistributionEstimate("code-841", "name-535");
        item.setStatus(LegacyDistributionEstimateStatus.RETIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(LegacyDistributionEstimateStatus.CREATED), "move");
    }
}

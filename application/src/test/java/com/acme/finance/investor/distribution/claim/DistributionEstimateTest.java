package com.acme.finance.investor.distribution.claim;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class DistributionEstimateTest {
    @Test
    void startsInRequested() {
        DistributionEstimate item = DistributionEstimates.newDistributionEstimate("code-547", "label-222");
        assertEquals(DistributionEstimateStatus.REQUESTED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToRevoked() {
        DistributionEstimate item = DistributionEstimates.newDistributionEstimate("code-547", "label-222");
        try {
            item.moveTo(DistributionEstimateStatus.REVOKED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(DistributionEstimateStatus.REVOKED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromExpired() {
        DistributionEstimate item = DistributionEstimates.newDistributionEstimate("code-547", "label-222");
        item.setStatus(DistributionEstimateStatus.EXPIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(DistributionEstimateStatus.REQUESTED), "move");
    }
}

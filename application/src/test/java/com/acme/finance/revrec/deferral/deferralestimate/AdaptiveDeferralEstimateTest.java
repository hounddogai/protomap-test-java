package com.acme.finance.revrec.deferral.deferralestimate;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class AdaptiveDeferralEstimateTest {
    @Test
    void startsInIdle() {
        AdaptiveDeferralEstimate item = AdaptiveDeferralEstimates.newAdaptiveDeferralEstimate("code-943", "title-895");
        assertEquals(AdaptiveDeferralEstimateStatus.IDLE, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToWarming() {
        AdaptiveDeferralEstimate item = AdaptiveDeferralEstimates.newAdaptiveDeferralEstimate("code-943", "title-895");
        try {
            item.moveTo(AdaptiveDeferralEstimateStatus.WARMING);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(AdaptiveDeferralEstimateStatus.WARMING, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromStopped() {
        AdaptiveDeferralEstimate item = AdaptiveDeferralEstimates.newAdaptiveDeferralEstimate("code-943", "title-895");
        item.setStatus(AdaptiveDeferralEstimateStatus.STOPPED);
        assertThrows(RuntimeException.class, () -> item.moveTo(AdaptiveDeferralEstimateStatus.IDLE), "move");
    }
}

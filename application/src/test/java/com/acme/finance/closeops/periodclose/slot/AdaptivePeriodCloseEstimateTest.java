package com.acme.finance.closeops.periodclose.slot;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class AdaptivePeriodCloseEstimateTest {
    @Test
    void startsInProposed() {
        AdaptivePeriodCloseEstimate item = AdaptivePeriodCloseEstimates.newAdaptivePeriodCloseEstimate("code-695", "label-920");
        assertEquals(AdaptivePeriodCloseEstimateStatus.PROPOSED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToWithdrawn() {
        AdaptivePeriodCloseEstimate item = AdaptivePeriodCloseEstimates.newAdaptivePeriodCloseEstimate("code-695", "label-920");
        try {
            item.moveTo(AdaptivePeriodCloseEstimateStatus.WITHDRAWN);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(AdaptivePeriodCloseEstimateStatus.WITHDRAWN, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromWithdrawn() {
        AdaptivePeriodCloseEstimate item = AdaptivePeriodCloseEstimates.newAdaptivePeriodCloseEstimate("code-695", "label-920");
        item.setStatus(AdaptivePeriodCloseEstimateStatus.WITHDRAWN);
        assertThrows(RuntimeException.class, () -> item.moveTo(AdaptivePeriodCloseEstimateStatus.PROPOSED), "move");
    }
}

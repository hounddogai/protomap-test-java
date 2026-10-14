package com.acme.finance.fpna.headcountplan.claim;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PrimaryHeadcountPlanEstimateTest {
    @Test
    void startsInNew() {
        PrimaryHeadcountPlanEstimate item = PrimaryHeadcountPlanEstimates.newPrimaryHeadcountPlanEstimate("code-5", "title-763");
        assertEquals(PrimaryHeadcountPlanEstimateStatus.NEW, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToFailed() {
        PrimaryHeadcountPlanEstimate item = PrimaryHeadcountPlanEstimates.newPrimaryHeadcountPlanEstimate("code-5", "title-763");
        try {
            item.moveTo(PrimaryHeadcountPlanEstimateStatus.FAILED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(PrimaryHeadcountPlanEstimateStatus.FAILED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromFailed() {
        PrimaryHeadcountPlanEstimate item = PrimaryHeadcountPlanEstimates.newPrimaryHeadcountPlanEstimate("code-5", "title-763");
        item.setStatus(PrimaryHeadcountPlanEstimateStatus.FAILED);
        assertThrows(RuntimeException.class, () -> item.moveTo(PrimaryHeadcountPlanEstimateStatus.NEW), "move");
    }
}

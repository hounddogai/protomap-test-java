package com.acme.finance.fpna.headcountplan.milestone;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class HeadcountPlanClaimTest {
    @Test
    void startsInNew() {
        HeadcountPlanClaim item = HeadcountPlanClaims.newHeadcountPlanClaim("code-330", "label-215");
        assertEquals(HeadcountPlanClaimStatus.NEW, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToRunning() {
        HeadcountPlanClaim item = HeadcountPlanClaims.newHeadcountPlanClaim("code-330", "label-215");
        try {
            item.moveTo(HeadcountPlanClaimStatus.RUNNING);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(HeadcountPlanClaimStatus.RUNNING, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromFailed() {
        HeadcountPlanClaim item = HeadcountPlanClaims.newHeadcountPlanClaim("code-330", "label-215");
        item.setStatus(HeadcountPlanClaimStatus.FAILED);
        assertThrows(RuntimeException.class, () -> item.moveTo(HeadcountPlanClaimStatus.NEW), "move");
    }
}

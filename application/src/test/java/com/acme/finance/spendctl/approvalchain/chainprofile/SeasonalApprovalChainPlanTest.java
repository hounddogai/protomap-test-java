package com.acme.finance.spendctl.approvalchain.chainprofile;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class SeasonalApprovalChainPlanTest {
    @Test
    void startsInProposed() {
        SeasonalApprovalChainPlan item = SeasonalApprovalChainPlans.newSeasonalApprovalChainPlan("code-150", "name-983");
        assertEquals(SeasonalApprovalChainPlanStatus.PROPOSED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToRejected() {
        SeasonalApprovalChainPlan item = SeasonalApprovalChainPlans.newSeasonalApprovalChainPlan("code-150", "name-983");
        try {
            item.moveTo(SeasonalApprovalChainPlanStatus.REJECTED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(SeasonalApprovalChainPlanStatus.REJECTED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromWithdrawn() {
        SeasonalApprovalChainPlan item = SeasonalApprovalChainPlans.newSeasonalApprovalChainPlan("code-150", "name-983");
        item.setStatus(SeasonalApprovalChainPlanStatus.WITHDRAWN);
        assertThrows(RuntimeException.class, () -> item.moveTo(SeasonalApprovalChainPlanStatus.PROPOSED), "move");
    }
}

package com.acme.finance.investor.fund.assignment;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class FundPlanTest {
    @Test
    void startsInProposed() {
        FundPlan item = FundPlans.newFundPlan("code-476", "label-97");
        assertEquals(FundPlanStatus.PROPOSED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToApproved() {
        FundPlan item = FundPlans.newFundPlan("code-476", "label-97");
        try {
            item.moveTo(FundPlanStatus.APPROVED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(FundPlanStatus.APPROVED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromWithdrawn() {
        FundPlan item = FundPlans.newFundPlan("code-476", "label-97");
        item.setStatus(FundPlanStatus.WITHDRAWN);
        assertThrows(RuntimeException.class, () -> item.moveTo(FundPlanStatus.PROPOSED), "move");
    }
}

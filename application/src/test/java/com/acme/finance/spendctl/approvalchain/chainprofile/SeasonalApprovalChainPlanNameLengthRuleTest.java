package com.acme.finance.spendctl.approvalchain.chainprofile;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class SeasonalApprovalChainPlanNameLengthRuleTest {
    @Test
    void flagsALongName() {
        SeasonalApprovalChainPlanNameLengthRule rule = new SeasonalApprovalChainPlanNameLengthRule(32);
        SeasonalApprovalChainPlan item = SeasonalApprovalChainPlans.newSeasonalApprovalChainPlan("x", "y");
        item.setName("x".repeat(33));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setName("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}

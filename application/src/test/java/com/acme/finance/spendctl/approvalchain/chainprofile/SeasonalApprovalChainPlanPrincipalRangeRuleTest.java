package com.acme.finance.spendctl.approvalchain.chainprofile;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class SeasonalApprovalChainPlanPrincipalRangeRuleTest {
    @Test
    void flagsValuesAbovePrincipal() {
        SeasonalApprovalChainPlanPrincipalRangeRule rule = new SeasonalApprovalChainPlanPrincipalRangeRule(3.0, 3178.3);
        SeasonalApprovalChainPlan item = SeasonalApprovalChainPlans.newSeasonalApprovalChainPlan("x", "y");
        item.setPrincipal(3179.8);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}

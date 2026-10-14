package com.acme.finance.spendctl.approvalchain.chainprofile;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class SeasonalApprovalChainPlanRequiredFiscalPeriodRuleTest {
    @Test
    void flagsABlankFiscalPeriod() {
        SeasonalApprovalChainPlanRequiredFiscalPeriodRule rule = new SeasonalApprovalChainPlanRequiredFiscalPeriodRule("seasonal approval chain plan needs this field");
        SeasonalApprovalChainPlan item = SeasonalApprovalChainPlans.newSeasonalApprovalChainPlan("", "");
        item.setFiscalPeriod("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}

package com.acme.finance.investor.fund.assignment;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class FundPlanRequiredLabelRuleTest {
    @Test
    void flagsABlankLabel() {
        FundPlanRequiredLabelRule rule = new FundPlanRequiredLabelRule("fund plan needs a value");
        FundPlan item = FundPlans.newFundPlan("", "");
        item.setLabel("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}

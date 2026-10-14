package com.acme.finance.investor.fund.assignment;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class FundPlanCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        FundPlanCodeLengthRule rule = new FundPlanCodeLengthRule(32);
        FundPlan item = FundPlans.newFundPlan("x", "y");
        item.setCode("x".repeat(33));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}

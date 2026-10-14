package com.acme.finance.investor.fund.assignment;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class FundPlanRequiredLocaleRuleTest {
    @Test
    void flagsABlankLocale() {
        FundPlanRequiredLocaleRule rule = new FundPlanRequiredLocaleRule("fund plan needs an entry");
        FundPlan item = FundPlans.newFundPlan("", "");
        item.setLocale("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}

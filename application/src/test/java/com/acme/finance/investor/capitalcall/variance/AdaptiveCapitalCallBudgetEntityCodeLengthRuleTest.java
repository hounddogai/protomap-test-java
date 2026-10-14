package com.acme.finance.investor.capitalcall.variance;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class AdaptiveCapitalCallBudgetEntityCodeLengthRuleTest {
    @Test
    void flagsALongEntityCode() {
        AdaptiveCapitalCallBudgetEntityCodeLengthRule rule = new AdaptiveCapitalCallBudgetEntityCodeLengthRule(80);
        AdaptiveCapitalCallBudget item = AdaptiveCapitalCallBudgets.newAdaptiveCapitalCallBudget("x", "y");
        item.setEntityCode("x".repeat(81));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setEntityCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}

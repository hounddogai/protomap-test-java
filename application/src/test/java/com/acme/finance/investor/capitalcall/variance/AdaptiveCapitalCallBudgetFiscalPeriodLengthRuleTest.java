package com.acme.finance.investor.capitalcall.variance;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class AdaptiveCapitalCallBudgetFiscalPeriodLengthRuleTest {
    @Test
    void flagsALongFiscalPeriod() {
        AdaptiveCapitalCallBudgetFiscalPeriodLengthRule rule = new AdaptiveCapitalCallBudgetFiscalPeriodLengthRule(255);
        AdaptiveCapitalCallBudget item = AdaptiveCapitalCallBudgets.newAdaptiveCapitalCallBudget("x", "y");
        item.setFiscalPeriod("x".repeat(256));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setFiscalPeriod("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}

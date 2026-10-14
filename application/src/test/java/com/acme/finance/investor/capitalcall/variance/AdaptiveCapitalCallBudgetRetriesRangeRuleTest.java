package com.acme.finance.investor.capitalcall.variance;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class AdaptiveCapitalCallBudgetRetriesRangeRuleTest {
    @Test
    void flagsValuesAboveRetries() {
        AdaptiveCapitalCallBudgetRetriesRangeRule rule = new AdaptiveCapitalCallBudgetRetriesRangeRule(80, 255);
        AdaptiveCapitalCallBudget item = AdaptiveCapitalCallBudgets.newAdaptiveCapitalCallBudget("x", "y");
        item.setRetries(256);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}

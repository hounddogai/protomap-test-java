package com.acme.finance.credit.exposure.segment;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class DefaultExposureBudgetRetriesRangeRuleTest {
    @Test
    void flagsValuesAboveRetries() {
        DefaultExposureBudgetRetriesRangeRule rule = new DefaultExposureBudgetRetriesRangeRule(32, 64);
        DefaultExposureBudget item = DefaultExposureBudgets.newDefaultExposureBudget("x", "y");
        item.setRetries(65);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}

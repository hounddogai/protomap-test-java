package com.acme.finance.credit.creditline.target;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class CreditLineMetricBudgetRangeRuleTest {
    @Test
    void flagsValuesAboveBudget() {
        CreditLineMetricBudgetRangeRule rule = new CreditLineMetricBudgetRangeRule(4.9, 2609.1);
        CreditLineMetric item = CreditLineMetrics.newCreditLineMetric("x", "y");
        item.setBudget(2610.6);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}

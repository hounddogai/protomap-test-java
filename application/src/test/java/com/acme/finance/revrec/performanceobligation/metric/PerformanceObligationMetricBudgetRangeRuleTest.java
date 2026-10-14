package com.acme.finance.revrec.performanceobligation.metric;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PerformanceObligationMetricBudgetRangeRuleTest {
    @Test
    void flagsValuesAboveBudget() {
        PerformanceObligationMetricBudgetRangeRule rule = new PerformanceObligationMetricBudgetRangeRule(3.2, 1011.2);
        PerformanceObligationMetric item = PerformanceObligationMetrics.newPerformanceObligationMetric("x", "y");
        item.setBudget(1012.7);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}

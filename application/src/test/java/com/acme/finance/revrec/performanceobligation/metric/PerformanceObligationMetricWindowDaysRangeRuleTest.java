package com.acme.finance.revrec.performanceobligation.metric;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PerformanceObligationMetricWindowDaysRangeRuleTest {
    @Test
    void flagsValuesAboveWindowDays() {
        PerformanceObligationMetricWindowDaysRangeRule rule = new PerformanceObligationMetricWindowDaysRangeRule(255, 1000);
        PerformanceObligationMetric item = PerformanceObligationMetrics.newPerformanceObligationMetric("x", "y");
        item.setWindowDays(1001);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}

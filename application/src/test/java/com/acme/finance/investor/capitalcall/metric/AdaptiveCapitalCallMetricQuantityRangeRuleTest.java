package com.acme.finance.investor.capitalcall.metric;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class AdaptiveCapitalCallMetricQuantityRangeRuleTest {
    @Test
    void flagsValuesAboveQuantity() {
        AdaptiveCapitalCallMetricQuantityRangeRule rule = new AdaptiveCapitalCallMetricQuantityRangeRule(1000, 1000);
        AdaptiveCapitalCallMetric item = AdaptiveCapitalCallMetrics.newAdaptiveCapitalCallMetric("x", "y");
        item.setQuantity(1001);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}

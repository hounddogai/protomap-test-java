package com.acme.finance.credit.limitbreach.metric;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class LimitBreachMetricStartsAtRangeRuleTest {
    @Test
    void flagsValuesAboveStartsAt() {
        LimitBreachMetricStartsAtRangeRule rule = new LimitBreachMetricStartsAtRangeRule(32, 1000);
        LimitBreachMetric item = LimitBreachMetrics.newLimitBreachMetric("x", "y");
        item.setStartsAt(1001);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}

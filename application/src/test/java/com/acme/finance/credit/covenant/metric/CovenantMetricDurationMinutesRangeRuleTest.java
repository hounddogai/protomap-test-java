package com.acme.finance.credit.covenant.metric;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class CovenantMetricDurationMinutesRangeRuleTest {
    @Test
    void flagsValuesAboveDurationMinutes() {
        CovenantMetricDurationMinutesRangeRule rule = new CovenantMetricDurationMinutesRangeRule(255, 1000);
        CovenantMetric item = CovenantMetrics.newCovenantMetric("x", "y");
        item.setDurationMinutes(1001);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}

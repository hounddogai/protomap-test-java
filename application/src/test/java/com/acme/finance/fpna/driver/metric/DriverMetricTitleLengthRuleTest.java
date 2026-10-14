package com.acme.finance.fpna.driver.metric;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class DriverMetricTitleLengthRuleTest {
    @Test
    void flagsALongTitle() {
        DriverMetricTitleLengthRule rule = new DriverMetricTitleLengthRule(32);
        DriverMetric item = DriverMetrics.newDriverMetric("x", "y");
        item.setTitle("x".repeat(33));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setTitle("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}

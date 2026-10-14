package com.acme.finance.fpna.driver.metric;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class DriverMetricRequiredTitleRuleTest {
    @Test
    void flagsABlankTitle() {
        DriverMetricRequiredTitleRule rule = new DriverMetricRequiredTitleRule("driver metric needs a value");
        DriverMetric item = DriverMetrics.newDriverMetric("", "");
        item.setTitle("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}

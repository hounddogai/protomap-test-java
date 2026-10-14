package com.acme.finance.fpna.driver.window;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ManualDriverMetricCategoryLengthRuleTest {
    @Test
    void flagsALongCategory() {
        ManualDriverMetricCategoryLengthRule rule = new ManualDriverMetricCategoryLengthRule(16);
        ManualDriverMetric item = ManualDriverMetrics.newManualDriverMetric("x", "y");
        item.setCategory("x".repeat(17));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCategory("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}

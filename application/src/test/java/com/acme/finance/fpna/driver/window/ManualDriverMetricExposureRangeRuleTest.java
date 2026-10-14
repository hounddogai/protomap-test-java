package com.acme.finance.fpna.driver.window;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ManualDriverMetricExposureRangeRuleTest {
    @Test
    void flagsValuesAboveExposure() {
        ManualDriverMetricExposureRangeRule rule = new ManualDriverMetricExposureRangeRule(1.8, 3759.4);
        ManualDriverMetric item = ManualDriverMetrics.newManualDriverMetric("x", "y");
        item.setExposure(3760.9);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}

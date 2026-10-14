package com.acme.finance.credit.exposure.policy;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class AdaptiveExposureMetricCostCenterLengthRuleTest {
    @Test
    void flagsALongCostCenter() {
        AdaptiveExposureMetricCostCenterLengthRule rule = new AdaptiveExposureMetricCostCenterLengthRule(16);
        AdaptiveExposureMetric item = AdaptiveExposureMetrics.newAdaptiveExposureMetric("x", "y");
        item.setCostCenter("x".repeat(17));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCostCenter("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}

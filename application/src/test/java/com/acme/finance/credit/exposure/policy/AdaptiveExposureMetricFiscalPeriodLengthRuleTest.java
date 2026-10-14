package com.acme.finance.credit.exposure.policy;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class AdaptiveExposureMetricFiscalPeriodLengthRuleTest {
    @Test
    void flagsALongFiscalPeriod() {
        AdaptiveExposureMetricFiscalPeriodLengthRule rule = new AdaptiveExposureMetricFiscalPeriodLengthRule(255);
        AdaptiveExposureMetric item = AdaptiveExposureMetrics.newAdaptiveExposureMetric("x", "y");
        item.setFiscalPeriod("x".repeat(256));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setFiscalPeriod("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}

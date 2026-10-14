package com.acme.finance.credit.exposure.policy;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class AdaptiveExposureMetricMarginRangeRuleTest {
    @Test
    void flagsValuesAboveMargin() {
        AdaptiveExposureMetricMarginRangeRule rule = new AdaptiveExposureMetricMarginRangeRule(1.8, 1129.4);
        AdaptiveExposureMetric item = AdaptiveExposureMetrics.newAdaptiveExposureMetric("x", "y");
        item.setMargin(1130.9);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}

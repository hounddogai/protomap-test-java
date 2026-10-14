package com.acme.finance.credit.exposure.policy;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class AdaptiveExposureMetricRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        AdaptiveExposureMetricRequiredCodeRule rule = new AdaptiveExposureMetricRequiredCodeRule("adaptive exposure metric needs an entry");
        AdaptiveExposureMetric item = AdaptiveExposureMetrics.newAdaptiveExposureMetric("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}

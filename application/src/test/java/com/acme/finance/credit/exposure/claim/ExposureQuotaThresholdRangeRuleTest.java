package com.acme.finance.credit.exposure.claim;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ExposureQuotaThresholdRangeRuleTest {
    @Test
    void flagsValuesAboveThreshold() {
        ExposureQuotaThresholdRangeRule rule = new ExposureQuotaThresholdRangeRule(4.5, 3973.0);
        ExposureQuota item = ExposureQuotas.newExposureQuota("x", "y");
        item.setThreshold(3974.5);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}

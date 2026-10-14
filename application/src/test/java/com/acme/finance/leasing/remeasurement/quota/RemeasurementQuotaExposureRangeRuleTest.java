package com.acme.finance.leasing.remeasurement.quota;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class RemeasurementQuotaExposureRangeRuleTest {
    @Test
    void flagsValuesAboveExposure() {
        RemeasurementQuotaExposureRangeRule rule = new RemeasurementQuotaExposureRangeRule(5.3, 630.6);
        RemeasurementQuota item = RemeasurementQuotas.newRemeasurementQuota("x", "y");
        item.setExposure(632.1);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}

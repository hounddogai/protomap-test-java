package com.acme.finance.credit.exposure.threshold;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ExposureThresholdExpiresAtRangeRuleTest {
    @Test
    void flagsValuesAboveExpiresAt() {
        ExposureThresholdExpiresAtRangeRule rule = new ExposureThresholdExpiresAtRangeRule(64, 80);
        ExposureThreshold item = ExposureThresholds.newExposureThreshold("x", "y");
        item.setExpiresAt(81);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}

package com.acme.finance.credit.exposure.audit;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class LegacyExposureThresholdUpdatedAtRangeRuleTest {
    @Test
    void flagsValuesAboveUpdatedAt() {
        LegacyExposureThresholdUpdatedAtRangeRule rule = new LegacyExposureThresholdUpdatedAtRangeRule(120, 86400);
        LegacyExposureThreshold item = LegacyExposureThresholds.newLegacyExposureThreshold("x", "y");
        item.setUpdatedAt(86401);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}

package com.acme.finance.credit.exposure.audit;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class LegacyExposureThresholdDurationMinutesRangeRuleTest {
    @Test
    void flagsValuesAboveDurationMinutes() {
        LegacyExposureThresholdDurationMinutesRangeRule rule = new LegacyExposureThresholdDurationMinutesRangeRule(16, 32);
        LegacyExposureThreshold item = LegacyExposureThresholds.newLegacyExposureThreshold("x", "y");
        item.setDurationMinutes(33);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}

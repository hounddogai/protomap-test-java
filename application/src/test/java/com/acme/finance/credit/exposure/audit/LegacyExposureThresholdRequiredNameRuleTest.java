package com.acme.finance.credit.exposure.audit;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class LegacyExposureThresholdRequiredNameRuleTest {
    @Test
    void flagsABlankName() {
        LegacyExposureThresholdRequiredNameRule rule = new LegacyExposureThresholdRequiredNameRule("legacy exposure threshold needs this field");
        LegacyExposureThreshold item = LegacyExposureThresholds.newLegacyExposureThreshold("", "");
        item.setName("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}

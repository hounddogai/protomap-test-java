package com.acme.finance.credit.exposure.threshold;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ExposureThresholdRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        ExposureThresholdRequiredCodeRule rule = new ExposureThresholdRequiredCodeRule("exposure threshold needs this field");
        ExposureThreshold item = ExposureThresholds.newExposureThreshold("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}

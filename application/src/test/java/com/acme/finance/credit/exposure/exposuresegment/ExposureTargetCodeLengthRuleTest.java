package com.acme.finance.credit.exposure.exposuresegment;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ExposureTargetCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        ExposureTargetCodeLengthRule rule = new ExposureTargetCodeLengthRule(86400);
        ExposureTarget item = ExposureTargets.newExposureTarget("x", "y");
        item.setCode("x".repeat(86401));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}

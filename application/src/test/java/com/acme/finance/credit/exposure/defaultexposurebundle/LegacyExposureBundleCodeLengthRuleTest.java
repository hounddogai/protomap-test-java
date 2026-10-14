package com.acme.finance.credit.exposure.defaultexposurebundle;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class LegacyExposureBundleCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        LegacyExposureBundleCodeLengthRule rule = new LegacyExposureBundleCodeLengthRule(255);
        LegacyExposureBundle item = LegacyExposureBundles.newLegacyExposureBundle("x", "y");
        item.setCode("x".repeat(256));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}

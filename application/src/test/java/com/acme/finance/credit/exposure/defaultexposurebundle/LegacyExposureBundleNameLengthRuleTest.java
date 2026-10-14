package com.acme.finance.credit.exposure.defaultexposurebundle;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class LegacyExposureBundleNameLengthRuleTest {
    @Test
    void flagsALongName() {
        LegacyExposureBundleNameLengthRule rule = new LegacyExposureBundleNameLengthRule(255);
        LegacyExposureBundle item = LegacyExposureBundles.newLegacyExposureBundle("x", "y");
        item.setName("x".repeat(256));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setName("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}

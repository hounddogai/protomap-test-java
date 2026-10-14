package com.acme.finance.credit.exposure.defaultexposurebundle;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class LegacyExposureBundleCurrencyLengthRuleTest {
    @Test
    void flagsALongCurrency() {
        LegacyExposureBundleCurrencyLengthRule rule = new LegacyExposureBundleCurrencyLengthRule(86400);
        LegacyExposureBundle item = LegacyExposureBundles.newLegacyExposureBundle("x", "y");
        item.setCurrency("x".repeat(86401));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCurrency("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}

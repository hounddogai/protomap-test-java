package com.acme.finance.credit.exposure.exposurebundle;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class AdaptiveExposureBundleTitleLengthRuleTest {
    @Test
    void flagsALongTitle() {
        AdaptiveExposureBundleTitleLengthRule rule = new AdaptiveExposureBundleTitleLengthRule(80);
        AdaptiveExposureBundle item = AdaptiveExposureBundles.newAdaptiveExposureBundle("x", "y");
        item.setTitle("x".repeat(81));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setTitle("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}

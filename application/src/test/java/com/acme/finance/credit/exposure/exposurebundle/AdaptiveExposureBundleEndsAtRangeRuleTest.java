package com.acme.finance.credit.exposure.exposurebundle;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class AdaptiveExposureBundleEndsAtRangeRuleTest {
    @Test
    void flagsValuesAboveEndsAt() {
        AdaptiveExposureBundleEndsAtRangeRule rule = new AdaptiveExposureBundleEndsAtRangeRule(64, 1000);
        AdaptiveExposureBundle item = AdaptiveExposureBundles.newAdaptiveExposureBundle("x", "y");
        item.setEndsAt(1001);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}

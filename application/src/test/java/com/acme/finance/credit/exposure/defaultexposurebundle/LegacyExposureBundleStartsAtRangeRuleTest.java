package com.acme.finance.credit.exposure.defaultexposurebundle;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class LegacyExposureBundleStartsAtRangeRuleTest {
    @Test
    void flagsValuesAboveStartsAt() {
        LegacyExposureBundleStartsAtRangeRule rule = new LegacyExposureBundleStartsAtRangeRule(120, 3600);
        LegacyExposureBundle item = LegacyExposureBundles.newLegacyExposureBundle("x", "y");
        item.setStartsAt(3601);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}

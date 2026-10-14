package com.acme.finance.credit.exposure.budget;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class TieredExposureBundleDurationMinutesRangeRuleTest {
    @Test
    void flagsValuesAboveDurationMinutes() {
        TieredExposureBundleDurationMinutesRangeRule rule = new TieredExposureBundleDurationMinutesRangeRule(32, 120);
        TieredExposureBundle item = TieredExposureBundles.newTieredExposureBundle("x", "y");
        item.setDurationMinutes(121);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}

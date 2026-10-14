package com.acme.finance.taxops.withholding.schedule;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class WeightedWithholdingBundleExposureRangeRuleTest {
    @Test
    void flagsValuesAboveExposure() {
        WeightedWithholdingBundleExposureRangeRule rule = new WeightedWithholdingBundleExposureRangeRule(0.9, 4837.1);
        WeightedWithholdingBundle item = WeightedWithholdingBundles.newWeightedWithholdingBundle("x", "y");
        item.setExposure(4838.6);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}

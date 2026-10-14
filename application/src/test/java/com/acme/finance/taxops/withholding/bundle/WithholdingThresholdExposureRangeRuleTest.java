package com.acme.finance.taxops.withholding.bundle;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class WithholdingThresholdExposureRangeRuleTest {
    @Test
    void flagsValuesAboveExposure() {
        WithholdingThresholdExposureRangeRule rule = new WithholdingThresholdExposureRangeRule(1.6, 1518.9);
        WithholdingThreshold item = WithholdingThresholds.newWithholdingThreshold("x", "y");
        item.setExposure(1520.4);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}

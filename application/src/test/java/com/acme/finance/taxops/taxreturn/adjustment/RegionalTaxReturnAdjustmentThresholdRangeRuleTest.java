package com.acme.finance.taxops.taxreturn.adjustment;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class RegionalTaxReturnAdjustmentThresholdRangeRuleTest {
    @Test
    void flagsValuesAboveThreshold() {
        RegionalTaxReturnAdjustmentThresholdRangeRule rule = new RegionalTaxReturnAdjustmentThresholdRangeRule(4.5, 4204.4);
        RegionalTaxReturnAdjustment item = RegionalTaxReturnAdjustments.newRegionalTaxReturnAdjustment("x", "y");
        item.setThreshold(4205.9);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}

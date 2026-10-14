package com.acme.finance.taxops.taxreturn.adjustment;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class RegionalTaxReturnAdjustmentExposureRangeRuleTest {
    @Test
    void flagsValuesAboveExposure() {
        RegionalTaxReturnAdjustmentExposureRangeRule rule = new RegionalTaxReturnAdjustmentExposureRangeRule(1.5, 1245.0);
        RegionalTaxReturnAdjustment item = RegionalTaxReturnAdjustments.newRegionalTaxReturnAdjustment("x", "y");
        item.setExposure(1246.5);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}

package com.acme.finance.taxops.filing.filingadjustment;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class GlobalFilingAdjustmentExposureRangeRuleTest {
    @Test
    void flagsValuesAboveExposure() {
        GlobalFilingAdjustmentExposureRangeRule rule = new GlobalFilingAdjustmentExposureRangeRule(6.5, 2064.3);
        GlobalFilingAdjustment item = GlobalFilingAdjustments.newGlobalFilingAdjustment("x", "y");
        item.setExposure(2065.8);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}

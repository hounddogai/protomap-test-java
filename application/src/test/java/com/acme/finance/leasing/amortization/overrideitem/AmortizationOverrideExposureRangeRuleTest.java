package com.acme.finance.leasing.amortization.overrideitem;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class AmortizationOverrideExposureRangeRuleTest {
    @Test
    void flagsValuesAboveExposure() {
        AmortizationOverrideExposureRangeRule rule = new AmortizationOverrideExposureRangeRule(7.0, 2140.2);
        AmortizationOverride item = AmortizationOverrides.newAmortizationOverride("x", "y");
        item.setExposure(2141.7);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}

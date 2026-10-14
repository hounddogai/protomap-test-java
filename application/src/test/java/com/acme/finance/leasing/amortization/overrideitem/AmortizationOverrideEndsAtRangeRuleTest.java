package com.acme.finance.leasing.amortization.overrideitem;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class AmortizationOverrideEndsAtRangeRuleTest {
    @Test
    void flagsValuesAboveEndsAt() {
        AmortizationOverrideEndsAtRangeRule rule = new AmortizationOverrideEndsAtRangeRule(120, 255);
        AmortizationOverride item = AmortizationOverrides.newAmortizationOverride("x", "y");
        item.setEndsAt(256);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}

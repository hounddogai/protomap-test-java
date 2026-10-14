package com.acme.finance.leasing.amortization.overrideitem;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class AmortizationOverrideSegmentLengthRuleTest {
    @Test
    void flagsALongSegment() {
        AmortizationOverrideSegmentLengthRule rule = new AmortizationOverrideSegmentLengthRule(120);
        AmortizationOverride item = AmortizationOverrides.newAmortizationOverride("x", "y");
        item.setSegment("x".repeat(121));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setSegment("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}

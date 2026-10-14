package com.acme.finance.leasing.amortization.group;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class AmortizationTierSegmentLengthRuleTest {
    @Test
    void flagsALongSegment() {
        AmortizationTierSegmentLengthRule rule = new AmortizationTierSegmentLengthRule(3600);
        AmortizationTier item = AmortizationTiers.newAmortizationTier("x", "y");
        item.setSegment("x".repeat(3601));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setSegment("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}

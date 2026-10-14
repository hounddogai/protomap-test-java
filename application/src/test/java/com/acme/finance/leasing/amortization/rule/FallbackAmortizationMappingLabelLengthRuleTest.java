package com.acme.finance.leasing.amortization.rule;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class FallbackAmortizationMappingLabelLengthRuleTest {
    @Test
    void flagsALongLabel() {
        FallbackAmortizationMappingLabelLengthRule rule = new FallbackAmortizationMappingLabelLengthRule(86400);
        FallbackAmortizationMapping item = FallbackAmortizationMappings.newFallbackAmortizationMapping("x", "y");
        item.setLabel("x".repeat(86401));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setLabel("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}

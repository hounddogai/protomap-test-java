package com.acme.finance.leasing.amortization.rule;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class FallbackAmortizationMappingEndsAtRangeRuleTest {
    @Test
    void flagsValuesAboveEndsAt() {
        FallbackAmortizationMappingEndsAtRangeRule rule = new FallbackAmortizationMappingEndsAtRangeRule(120, 86400);
        FallbackAmortizationMapping item = FallbackAmortizationMappings.newFallbackAmortizationMapping("x", "y");
        item.setEndsAt(86401);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}

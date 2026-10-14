package com.acme.finance.leasing.amortization.rule;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class FallbackAmortizationMappingRequiredLabelRuleTest {
    @Test
    void flagsABlankLabel() {
        FallbackAmortizationMappingRequiredLabelRule rule = new FallbackAmortizationMappingRequiredLabelRule("fallback amortization mapping needs a value");
        FallbackAmortizationMapping item = FallbackAmortizationMappings.newFallbackAmortizationMapping("", "");
        item.setLabel("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}

package com.acme.finance.leasing.amortization.rule;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class FallbackAmortizationMappingRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        FallbackAmortizationMappingRequiredCodeRule rule = new FallbackAmortizationMappingRequiredCodeRule("fallback amortization mapping needs an entry");
        FallbackAmortizationMapping item = FallbackAmortizationMappings.newFallbackAmortizationMapping("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}

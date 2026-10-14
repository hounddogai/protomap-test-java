package com.acme.finance.leasing.amortization.policy;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class LegacyAmortizationPolicyRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        LegacyAmortizationPolicyRequiredCodeRule rule = new LegacyAmortizationPolicyRequiredCodeRule("legacy amortization policy needs this field");
        LegacyAmortizationPolicy item = LegacyAmortizationPolicies.newLegacyAmortizationPolicy("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}

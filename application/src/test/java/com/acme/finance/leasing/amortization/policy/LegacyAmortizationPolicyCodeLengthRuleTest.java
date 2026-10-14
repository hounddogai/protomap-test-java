package com.acme.finance.leasing.amortization.policy;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class LegacyAmortizationPolicyCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        LegacyAmortizationPolicyCodeLengthRule rule = new LegacyAmortizationPolicyCodeLengthRule(255);
        LegacyAmortizationPolicy item = LegacyAmortizationPolicies.newLegacyAmortizationPolicy("x", "y");
        item.setCode("x".repeat(256));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}

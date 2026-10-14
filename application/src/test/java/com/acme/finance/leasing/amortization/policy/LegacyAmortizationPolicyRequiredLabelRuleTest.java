package com.acme.finance.leasing.amortization.policy;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class LegacyAmortizationPolicyRequiredLabelRuleTest {
    @Test
    void flagsABlankLabel() {
        LegacyAmortizationPolicyRequiredLabelRule rule = new LegacyAmortizationPolicyRequiredLabelRule("legacy amortization policy needs this field");
        LegacyAmortizationPolicy item = LegacyAmortizationPolicies.newLegacyAmortizationPolicy("", "");
        item.setLabel("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}

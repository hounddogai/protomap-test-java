package com.acme.finance.leasing.amortization.policy;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class LegacyAmortizationPolicyOwnerIdLengthRuleTest {
    @Test
    void flagsALongOwnerId() {
        LegacyAmortizationPolicyOwnerIdLengthRule rule = new LegacyAmortizationPolicyOwnerIdLengthRule(80);
        LegacyAmortizationPolicy item = LegacyAmortizationPolicies.newLegacyAmortizationPolicy("x", "y");
        item.setOwnerId("x".repeat(81));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setOwnerId("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}

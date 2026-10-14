package com.acme.finance.leasing.renewal.proposal;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class WeightedRenewalOverrideGlAccountLengthRuleTest {
    @Test
    void flagsALongGlAccount() {
        WeightedRenewalOverrideGlAccountLengthRule rule = new WeightedRenewalOverrideGlAccountLengthRule(86400);
        WeightedRenewalOverride item = WeightedRenewalOverrides.newWeightedRenewalOverride("x", "y");
        item.setGlAccount("x".repeat(86401));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setGlAccount("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}

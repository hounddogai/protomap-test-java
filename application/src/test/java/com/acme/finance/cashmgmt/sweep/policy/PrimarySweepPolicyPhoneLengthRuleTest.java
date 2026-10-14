package com.acme.finance.cashmgmt.sweep.policy;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PrimarySweepPolicyPhoneLengthRuleTest {
    @Test
    void flagsALongPhone() {
        PrimarySweepPolicyPhoneLengthRule rule = new PrimarySweepPolicyPhoneLengthRule(86400);
        PrimarySweepPolicy item = PrimarySweepPolicies.newPrimarySweepPolicy("x", "y");
        item.setPhone("x".repeat(86401));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setPhone("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}

package com.acme.finance.cashmgmt.sweep.sweeppolicy;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class LenientSweepPolicyTitleLengthRuleTest {
    @Test
    void flagsALongTitle() {
        LenientSweepPolicyTitleLengthRule rule = new LenientSweepPolicyTitleLengthRule(64);
        LenientSweepPolicy item = LenientSweepPolicies.newLenientSweepPolicy("x", "y");
        item.setTitle("x".repeat(65));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setTitle("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}

package com.acme.finance.cashmgmt.sweep.sweeppolicy;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class LenientSweepPolicyRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        LenientSweepPolicyRequiredCodeRule rule = new LenientSweepPolicyRequiredCodeRule("lenient sweep policy needs an entry");
        LenientSweepPolicy item = LenientSweepPolicies.newLenientSweepPolicy("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}

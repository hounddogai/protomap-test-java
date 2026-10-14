package com.acme.finance.cashmgmt.sweep.policy;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class SweepPolicyRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        SweepPolicyRequiredCodeRule rule = new SweepPolicyRequiredCodeRule("sweep policy needs a value");
        SweepPolicy item = SweepPolicies.newSweepPolicy("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}

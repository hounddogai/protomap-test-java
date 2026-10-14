package com.acme.finance.cashmgmt.sweep.policy;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PrimarySweepPolicyLabelLengthRuleTest {
    @Test
    void flagsALongLabel() {
        PrimarySweepPolicyLabelLengthRule rule = new PrimarySweepPolicyLabelLengthRule(32);
        PrimarySweepPolicy item = PrimarySweepPolicies.newPrimarySweepPolicy("x", "y");
        item.setLabel("x".repeat(33));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setLabel("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}

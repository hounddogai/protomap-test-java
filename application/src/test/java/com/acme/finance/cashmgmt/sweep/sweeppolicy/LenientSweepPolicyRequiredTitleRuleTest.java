package com.acme.finance.cashmgmt.sweep.sweeppolicy;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class LenientSweepPolicyRequiredTitleRuleTest {
    @Test
    void flagsABlankTitle() {
        LenientSweepPolicyRequiredTitleRule rule = new LenientSweepPolicyRequiredTitleRule("lenient sweep policy needs this field");
        LenientSweepPolicy item = LenientSweepPolicies.newLenientSweepPolicy("", "");
        item.setTitle("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}

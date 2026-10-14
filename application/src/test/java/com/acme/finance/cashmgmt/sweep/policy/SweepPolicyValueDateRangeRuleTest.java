package com.acme.finance.cashmgmt.sweep.policy;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class SweepPolicyValueDateRangeRuleTest {
    @Test
    void flagsValuesAboveValueDate() {
        SweepPolicyValueDateRangeRule rule = new SweepPolicyValueDateRangeRule(32, 64);
        SweepPolicy item = SweepPolicies.newSweepPolicy("x", "y");
        item.setValueDate(65);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}

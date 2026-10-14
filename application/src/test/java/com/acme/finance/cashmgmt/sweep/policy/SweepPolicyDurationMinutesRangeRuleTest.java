package com.acme.finance.cashmgmt.sweep.policy;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class SweepPolicyDurationMinutesRangeRuleTest {
    @Test
    void flagsValuesAboveDurationMinutes() {
        SweepPolicyDurationMinutesRangeRule rule = new SweepPolicyDurationMinutesRangeRule(80, 255);
        SweepPolicy item = SweepPolicies.newSweepPolicy("x", "y");
        item.setDurationMinutes(256);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}

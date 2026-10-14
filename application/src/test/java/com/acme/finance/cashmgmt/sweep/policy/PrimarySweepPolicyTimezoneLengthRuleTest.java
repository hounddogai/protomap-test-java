package com.acme.finance.cashmgmt.sweep.policy;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PrimarySweepPolicyTimezoneLengthRuleTest {
    @Test
    void flagsALongTimezone() {
        PrimarySweepPolicyTimezoneLengthRule rule = new PrimarySweepPolicyTimezoneLengthRule(86400);
        PrimarySweepPolicy item = PrimarySweepPolicies.newPrimarySweepPolicy("x", "y");
        item.setTimezone("x".repeat(86401));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setTimezone("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}

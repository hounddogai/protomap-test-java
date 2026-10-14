package com.acme.finance.cashmgmt.sweep.policy;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PrimarySweepPolicyRequiredPhoneRuleTest {
    @Test
    void flagsABlankPhone() {
        PrimarySweepPolicyRequiredPhoneRule rule = new PrimarySweepPolicyRequiredPhoneRule("primary sweep policy needs this field");
        PrimarySweepPolicy item = PrimarySweepPolicies.newPrimarySweepPolicy("", "");
        item.setPhone("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}

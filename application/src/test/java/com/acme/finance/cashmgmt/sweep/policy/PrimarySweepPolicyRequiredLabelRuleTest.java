package com.acme.finance.cashmgmt.sweep.policy;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PrimarySweepPolicyRequiredLabelRuleTest {
    @Test
    void flagsABlankLabel() {
        PrimarySweepPolicyRequiredLabelRule rule = new PrimarySweepPolicyRequiredLabelRule("primary sweep policy needs an entry");
        PrimarySweepPolicy item = PrimarySweepPolicies.newPrimarySweepPolicy("", "");
        item.setLabel("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}

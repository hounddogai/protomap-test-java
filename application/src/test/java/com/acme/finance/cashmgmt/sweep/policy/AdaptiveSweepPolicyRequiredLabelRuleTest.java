package com.acme.finance.cashmgmt.sweep.policy;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class AdaptiveSweepPolicyRequiredLabelRuleTest {
    @Test
    void flagsABlankLabel() {
        AdaptiveSweepPolicyRequiredLabelRule rule = new AdaptiveSweepPolicyRequiredLabelRule("adaptive sweep policy needs an entry");
        AdaptiveSweepPolicy item = AdaptiveSweepPolicies.newAdaptiveSweepPolicy("", "");
        item.setLabel("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}

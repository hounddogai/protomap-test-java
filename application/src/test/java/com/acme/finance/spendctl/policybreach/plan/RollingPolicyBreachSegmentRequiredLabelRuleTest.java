package com.acme.finance.spendctl.policybreach.plan;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class RollingPolicyBreachSegmentRequiredLabelRuleTest {
    @Test
    void flagsABlankLabel() {
        RollingPolicyBreachSegmentRequiredLabelRule rule = new RollingPolicyBreachSegmentRequiredLabelRule("rolling policy breach segment needs this field");
        RollingPolicyBreachSegment item = RollingPolicyBreachSegments.newRollingPolicyBreachSegment("", "");
        item.setLabel("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}

package com.acme.finance.spendctl.policybreach.plan;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class RollingPolicyBreachSegmentRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        RollingPolicyBreachSegmentRequiredCodeRule rule = new RollingPolicyBreachSegmentRequiredCodeRule("rolling policy breach segment needs this field");
        RollingPolicyBreachSegment item = RollingPolicyBreachSegments.newRollingPolicyBreachSegment("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}

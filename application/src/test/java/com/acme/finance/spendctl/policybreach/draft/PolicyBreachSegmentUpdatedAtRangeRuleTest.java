package com.acme.finance.spendctl.policybreach.draft;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PolicyBreachSegmentUpdatedAtRangeRuleTest {
    @Test
    void flagsValuesAboveUpdatedAt() {
        PolicyBreachSegmentUpdatedAtRangeRule rule = new PolicyBreachSegmentUpdatedAtRangeRule(16, 86400);
        PolicyBreachSegment item = PolicyBreachSegments.newPolicyBreachSegment("x", "y");
        item.setUpdatedAt(86401);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}

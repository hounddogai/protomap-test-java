package com.acme.finance.spendctl.policybreach.draft;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PolicyBreachSegmentRequiredExternalRefRuleTest {
    @Test
    void flagsABlankExternalRef() {
        PolicyBreachSegmentRequiredExternalRefRule rule = new PolicyBreachSegmentRequiredExternalRefRule("policy breach segment needs a value");
        PolicyBreachSegment item = PolicyBreachSegments.newPolicyBreachSegment("", "");
        item.setExternalRef("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}

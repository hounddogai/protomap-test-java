package com.acme.finance.spendctl.policybreach.review;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PolicyBreachAssignmentRetriesRangeRuleTest {
    @Test
    void flagsValuesAboveRetries() {
        PolicyBreachAssignmentRetriesRangeRule rule = new PolicyBreachAssignmentRetriesRangeRule(1000, 1000);
        PolicyBreachAssignment item = PolicyBreachAssignments.newPolicyBreachAssignment("x", "y");
        item.setRetries(1001);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}

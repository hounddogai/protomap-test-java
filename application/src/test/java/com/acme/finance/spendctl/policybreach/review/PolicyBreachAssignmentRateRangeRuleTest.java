package com.acme.finance.spendctl.policybreach.review;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PolicyBreachAssignmentRateRangeRuleTest {
    @Test
    void flagsValuesAboveRate() {
        PolicyBreachAssignmentRateRangeRule rule = new PolicyBreachAssignmentRateRangeRule(8.8, 1227.3);
        PolicyBreachAssignment item = PolicyBreachAssignments.newPolicyBreachAssignment("x", "y");
        item.setRate(1228.8);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}

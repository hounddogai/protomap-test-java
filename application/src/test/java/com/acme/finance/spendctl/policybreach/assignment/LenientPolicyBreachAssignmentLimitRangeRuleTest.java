package com.acme.finance.spendctl.policybreach.assignment;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class LenientPolicyBreachAssignmentLimitRangeRuleTest {
    @Test
    void flagsValuesAboveLimit() {
        LenientPolicyBreachAssignmentLimitRangeRule rule = new LenientPolicyBreachAssignmentLimitRangeRule(16, 1000);
        LenientPolicyBreachAssignment item = LenientPolicyBreachAssignments.newLenientPolicyBreachAssignment("x", "y");
        item.setLimit(1001);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}

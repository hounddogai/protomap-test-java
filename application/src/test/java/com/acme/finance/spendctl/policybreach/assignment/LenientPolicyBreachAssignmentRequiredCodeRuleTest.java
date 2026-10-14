package com.acme.finance.spendctl.policybreach.assignment;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class LenientPolicyBreachAssignmentRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        LenientPolicyBreachAssignmentRequiredCodeRule rule = new LenientPolicyBreachAssignmentRequiredCodeRule("lenient policy breach assignment needs an entry");
        LenientPolicyBreachAssignment item = LenientPolicyBreachAssignments.newLenientPolicyBreachAssignment("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}

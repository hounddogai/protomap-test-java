package com.acme.finance.spendctl.policybreach.assignment;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class LenientPolicyBreachAssignmentRequiredChecksumRuleTest {
    @Test
    void flagsABlankChecksum() {
        LenientPolicyBreachAssignmentRequiredChecksumRule rule = new LenientPolicyBreachAssignmentRequiredChecksumRule(
                "lenient policy breach assignment needs this field");
        LenientPolicyBreachAssignment item = LenientPolicyBreachAssignments.newLenientPolicyBreachAssignment("", "");
        item.setChecksum("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}

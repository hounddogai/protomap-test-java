package com.acme.finance.credit.creditline.lineassignment;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class LenientCreditLineAssignmentRequiredTitleRuleTest {
    @Test
    void flagsABlankTitle() {
        LenientCreditLineAssignmentRequiredTitleRule rule = new LenientCreditLineAssignmentRequiredTitleRule("lenient credit line assignment needs a value");
        LenientCreditLineAssignment item = LenientCreditLineAssignments.newLenientCreditLineAssignment("", "");
        item.setTitle("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}

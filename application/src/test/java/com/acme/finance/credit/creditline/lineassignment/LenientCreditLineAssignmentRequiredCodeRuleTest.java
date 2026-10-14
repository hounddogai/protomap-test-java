package com.acme.finance.credit.creditline.lineassignment;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class LenientCreditLineAssignmentRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        LenientCreditLineAssignmentRequiredCodeRule rule = new LenientCreditLineAssignmentRequiredCodeRule("lenient credit line assignment needs an entry");
        LenientCreditLineAssignment item = LenientCreditLineAssignments.newLenientCreditLineAssignment("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}

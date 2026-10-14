package com.acme.finance.credit.creditline.lineplan;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class CreditLineAssignmentRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        CreditLineAssignmentRequiredCodeRule rule = new CreditLineAssignmentRequiredCodeRule("credit line assignment needs a value");
        CreditLineAssignment item = CreditLineAssignments.newCreditLineAssignment("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}

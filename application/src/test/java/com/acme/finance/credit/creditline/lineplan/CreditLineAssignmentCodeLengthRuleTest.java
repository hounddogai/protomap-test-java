package com.acme.finance.credit.creditline.lineplan;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class CreditLineAssignmentCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        CreditLineAssignmentCodeLengthRule rule = new CreditLineAssignmentCodeLengthRule(16);
        CreditLineAssignment item = CreditLineAssignments.newCreditLineAssignment("x", "y");
        item.setCode("x".repeat(17));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}

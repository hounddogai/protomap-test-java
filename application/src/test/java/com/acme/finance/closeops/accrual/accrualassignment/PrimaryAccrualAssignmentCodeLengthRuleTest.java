package com.acme.finance.closeops.accrual.accrualassignment;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PrimaryAccrualAssignmentCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        PrimaryAccrualAssignmentCodeLengthRule rule = new PrimaryAccrualAssignmentCodeLengthRule(16);
        PrimaryAccrualAssignment item = PrimaryAccrualAssignments.newPrimaryAccrualAssignment("x", "y");
        item.setCode("x".repeat(17));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}

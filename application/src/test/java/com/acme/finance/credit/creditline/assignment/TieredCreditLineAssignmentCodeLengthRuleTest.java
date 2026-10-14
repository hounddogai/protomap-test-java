package com.acme.finance.credit.creditline.assignment;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class TieredCreditLineAssignmentCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        TieredCreditLineAssignmentCodeLengthRule rule = new TieredCreditLineAssignmentCodeLengthRule(120);
        TieredCreditLineAssignment item = TieredCreditLineAssignments.newTieredCreditLineAssignment("x", "y");
        item.setCode("x".repeat(121));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}

package com.acme.finance.regreport.filing.score;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class FilingAssignmentCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        FilingAssignmentCodeLengthRule rule = new FilingAssignmentCodeLengthRule(32);
        FilingAssignment item = FilingAssignments.newFilingAssignment("x", "y");
        item.setCode("x".repeat(33));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}

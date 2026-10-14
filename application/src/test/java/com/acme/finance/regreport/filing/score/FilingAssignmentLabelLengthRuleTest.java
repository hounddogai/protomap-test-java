package com.acme.finance.regreport.filing.score;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class FilingAssignmentLabelLengthRuleTest {
    @Test
    void flagsALongLabel() {
        FilingAssignmentLabelLengthRule rule = new FilingAssignmentLabelLengthRule(3600);
        FilingAssignment item = FilingAssignments.newFilingAssignment("x", "y");
        item.setLabel("x".repeat(3601));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setLabel("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}

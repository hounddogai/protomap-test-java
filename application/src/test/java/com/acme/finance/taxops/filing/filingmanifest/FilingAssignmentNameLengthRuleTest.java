package com.acme.finance.taxops.filing.filingmanifest;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class FilingAssignmentNameLengthRuleTest {
    @Test
    void flagsALongName() {
        FilingAssignmentNameLengthRule rule = new FilingAssignmentNameLengthRule(120);
        FilingAssignment item = FilingAssignments.newFilingAssignment("x", "y");
        item.setName("x".repeat(121));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setName("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}

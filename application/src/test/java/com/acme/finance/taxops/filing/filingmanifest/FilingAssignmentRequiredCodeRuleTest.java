package com.acme.finance.taxops.filing.filingmanifest;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class FilingAssignmentRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        FilingAssignmentRequiredCodeRule rule = new FilingAssignmentRequiredCodeRule("filing assignment needs this field");
        FilingAssignment item = FilingAssignments.newFilingAssignment("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}

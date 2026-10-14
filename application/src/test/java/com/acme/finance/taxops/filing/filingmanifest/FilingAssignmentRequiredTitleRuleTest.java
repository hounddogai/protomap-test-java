package com.acme.finance.taxops.filing.filingmanifest;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class FilingAssignmentRequiredTitleRuleTest {
    @Test
    void flagsABlankTitle() {
        FilingAssignmentRequiredTitleRule rule = new FilingAssignmentRequiredTitleRule("filing assignment needs an entry");
        FilingAssignment item = FilingAssignments.newFilingAssignment("", "");
        item.setTitle("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}

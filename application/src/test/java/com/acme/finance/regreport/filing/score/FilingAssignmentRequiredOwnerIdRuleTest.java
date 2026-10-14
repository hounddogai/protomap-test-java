package com.acme.finance.regreport.filing.score;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class FilingAssignmentRequiredOwnerIdRuleTest {
    @Test
    void flagsABlankOwnerId() {
        FilingAssignmentRequiredOwnerIdRule rule = new FilingAssignmentRequiredOwnerIdRule("filing assignment needs this field");
        FilingAssignment item = FilingAssignments.newFilingAssignment("", "");
        item.setOwnerId("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}

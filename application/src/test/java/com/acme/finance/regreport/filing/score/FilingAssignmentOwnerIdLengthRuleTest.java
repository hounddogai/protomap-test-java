package com.acme.finance.regreport.filing.score;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class FilingAssignmentOwnerIdLengthRuleTest {
    @Test
    void flagsALongOwnerId() {
        FilingAssignmentOwnerIdLengthRule rule = new FilingAssignmentOwnerIdLengthRule(3600);
        FilingAssignment item = FilingAssignments.newFilingAssignment("x", "y");
        item.setOwnerId("x".repeat(3601));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setOwnerId("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}

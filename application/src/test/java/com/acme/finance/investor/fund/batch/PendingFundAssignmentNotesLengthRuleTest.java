package com.acme.finance.investor.fund.batch;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PendingFundAssignmentNotesLengthRuleTest {
    @Test
    void flagsALongNotes() {
        PendingFundAssignmentNotesLengthRule rule = new PendingFundAssignmentNotesLengthRule(86400);
        PendingFundAssignment item = PendingFundAssignments.newPendingFundAssignment("x", "y");
        item.setNotes("x".repeat(86401));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setNotes("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}

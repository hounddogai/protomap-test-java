package com.acme.finance.cashmgmt.cashposition.quota;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class DefaultCashPositionAssignmentNotesLengthRuleTest {
    @Test
    void flagsALongNotes() {
        DefaultCashPositionAssignmentNotesLengthRule rule = new DefaultCashPositionAssignmentNotesLengthRule(16);
        DefaultCashPositionAssignment item = DefaultCashPositionAssignments.newDefaultCashPositionAssignment("x", "y");
        item.setNotes("x".repeat(17));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setNotes("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}

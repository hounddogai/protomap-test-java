package com.acme.finance.regreport.validation.reservation;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ValidationSnapshotNotesLengthRuleTest {
    @Test
    void flagsALongNotes() {
        ValidationSnapshotNotesLengthRule rule = new ValidationSnapshotNotesLengthRule(1000);
        ValidationSnapshot item = ValidationSnapshots.newValidationSnapshot("x", "y");
        item.setNotes("x".repeat(1001));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setNotes("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}

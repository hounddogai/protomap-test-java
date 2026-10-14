package com.acme.finance.regreport.validation.reservation;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ValidationSnapshotRequiredNotesRuleTest {
    @Test
    void flagsABlankNotes() {
        ValidationSnapshotRequiredNotesRule rule = new ValidationSnapshotRequiredNotesRule("validation snapshot needs this field");
        ValidationSnapshot item = ValidationSnapshots.newValidationSnapshot("", "");
        item.setNotes("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}

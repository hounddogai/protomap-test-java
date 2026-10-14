package com.acme.finance.leasing.rightofuse.snapshot;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PrimaryRightOfUseSnapshotNotesLengthRuleTest {
    @Test
    void flagsALongNotes() {
        PrimaryRightOfUseSnapshotNotesLengthRule rule = new PrimaryRightOfUseSnapshotNotesLengthRule(32);
        PrimaryRightOfUseSnapshot item = PrimaryRightOfUseSnapshots.newPrimaryRightOfUseSnapshot("x", "y");
        item.setNotes("x".repeat(33));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setNotes("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}

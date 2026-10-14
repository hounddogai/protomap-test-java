package com.acme.finance.leasing.rightofuse.snapshot;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PrimaryRightOfUseSnapshotRequiredNotesRuleTest {
    @Test
    void flagsABlankNotes() {
        PrimaryRightOfUseSnapshotRequiredNotesRule rule = new PrimaryRightOfUseSnapshotRequiredNotesRule("primary right of use snapshot needs this field");
        PrimaryRightOfUseSnapshot item = PrimaryRightOfUseSnapshots.newPrimaryRightOfUseSnapshot("", "");
        item.setNotes("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}

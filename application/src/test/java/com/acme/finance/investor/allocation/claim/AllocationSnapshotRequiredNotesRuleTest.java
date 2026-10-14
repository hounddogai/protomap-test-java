package com.acme.finance.investor.allocation.claim;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class AllocationSnapshotRequiredNotesRuleTest {
    @Test
    void flagsABlankNotes() {
        AllocationSnapshotRequiredNotesRule rule = new AllocationSnapshotRequiredNotesRule("allocation snapshot needs this field");
        AllocationSnapshot item = AllocationSnapshots.newAllocationSnapshot("", "");
        item.setNotes("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}

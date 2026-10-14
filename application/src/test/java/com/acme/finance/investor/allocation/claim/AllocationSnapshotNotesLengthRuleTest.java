package com.acme.finance.investor.allocation.claim;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class AllocationSnapshotNotesLengthRuleTest {
    @Test
    void flagsALongNotes() {
        AllocationSnapshotNotesLengthRule rule = new AllocationSnapshotNotesLengthRule(3600);
        AllocationSnapshot item = AllocationSnapshots.newAllocationSnapshot("x", "y");
        item.setNotes("x".repeat(3601));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setNotes("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}

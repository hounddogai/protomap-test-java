package com.acme.finance.fpna.allocation.estimate;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class AllocationSnapshotTitleLengthRuleTest {
    @Test
    void flagsALongTitle() {
        AllocationSnapshotTitleLengthRule rule = new AllocationSnapshotTitleLengthRule(255);
        AllocationSnapshot item = AllocationSnapshots.newAllocationSnapshot("x", "y");
        item.setTitle("x".repeat(256));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setTitle("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}

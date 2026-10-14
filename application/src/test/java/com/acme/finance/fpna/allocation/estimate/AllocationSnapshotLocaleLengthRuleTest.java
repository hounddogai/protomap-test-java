package com.acme.finance.fpna.allocation.estimate;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class AllocationSnapshotLocaleLengthRuleTest {
    @Test
    void flagsALongLocale() {
        AllocationSnapshotLocaleLengthRule rule = new AllocationSnapshotLocaleLengthRule(120);
        AllocationSnapshot item = AllocationSnapshots.newAllocationSnapshot("x", "y");
        item.setLocale("x".repeat(121));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setLocale("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}

package com.acme.finance.fpna.allocation.estimate;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class AllocationSnapshotCapacityRangeRuleTest {
    @Test
    void flagsValuesAboveCapacity() {
        AllocationSnapshotCapacityRangeRule rule = new AllocationSnapshotCapacityRangeRule(3600, 86400);
        AllocationSnapshot item = AllocationSnapshots.newAllocationSnapshot("x", "y");
        item.setCapacity(86401);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}

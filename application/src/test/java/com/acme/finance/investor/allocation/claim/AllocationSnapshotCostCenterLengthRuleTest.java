package com.acme.finance.investor.allocation.claim;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class AllocationSnapshotCostCenterLengthRuleTest {
    @Test
    void flagsALongCostCenter() {
        AllocationSnapshotCostCenterLengthRule rule = new AllocationSnapshotCostCenterLengthRule(32);
        AllocationSnapshot item = AllocationSnapshots.newAllocationSnapshot("x", "y");
        item.setCostCenter("x".repeat(33));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCostCenter("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}

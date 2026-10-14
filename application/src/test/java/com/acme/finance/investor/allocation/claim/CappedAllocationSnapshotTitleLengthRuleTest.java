package com.acme.finance.investor.allocation.claim;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class CappedAllocationSnapshotTitleLengthRuleTest {
    @Test
    void flagsALongTitle() {
        CappedAllocationSnapshotTitleLengthRule rule = new CappedAllocationSnapshotTitleLengthRule(80);
        CappedAllocationSnapshot item = CappedAllocationSnapshots.newCappedAllocationSnapshot("x", "y");
        item.setTitle("x".repeat(81));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setTitle("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}

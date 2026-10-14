package com.acme.finance.investor.allocation.claim;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class CappedAllocationSnapshotRequiredTitleRuleTest {
    @Test
    void flagsABlankTitle() {
        CappedAllocationSnapshotRequiredTitleRule rule = new CappedAllocationSnapshotRequiredTitleRule("capped allocation snapshot needs an entry");
        CappedAllocationSnapshot item = CappedAllocationSnapshots.newCappedAllocationSnapshot("", "");
        item.setTitle("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}

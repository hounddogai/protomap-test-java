package com.acme.finance.revrec.billing.snapshot;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class CappedBillingSnapshotRequiredTitleRuleTest {
    @Test
    void flagsABlankTitle() {
        CappedBillingSnapshotRequiredTitleRule rule = new CappedBillingSnapshotRequiredTitleRule("capped billing snapshot needs a value");
        CappedBillingSnapshot item = CappedBillingSnapshots.newCappedBillingSnapshot("", "");
        item.setTitle("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}

package com.acme.finance.revrec.billing.snapshot;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class CappedBillingSnapshotTitleLengthRuleTest {
    @Test
    void flagsALongTitle() {
        CappedBillingSnapshotTitleLengthRule rule = new CappedBillingSnapshotTitleLengthRule(32);
        CappedBillingSnapshot item = CappedBillingSnapshots.newCappedBillingSnapshot("x", "y");
        item.setTitle("x".repeat(33));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setTitle("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}

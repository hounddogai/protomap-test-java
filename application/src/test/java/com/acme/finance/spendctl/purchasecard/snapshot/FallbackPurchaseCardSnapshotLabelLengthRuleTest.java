package com.acme.finance.spendctl.purchasecard.snapshot;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class FallbackPurchaseCardSnapshotLabelLengthRuleTest {
    @Test
    void flagsALongLabel() {
        FallbackPurchaseCardSnapshotLabelLengthRule rule = new FallbackPurchaseCardSnapshotLabelLengthRule(32);
        FallbackPurchaseCardSnapshot item = FallbackPurchaseCardSnapshots.newFallbackPurchaseCardSnapshot("x", "y");
        item.setLabel("x".repeat(33));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setLabel("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}

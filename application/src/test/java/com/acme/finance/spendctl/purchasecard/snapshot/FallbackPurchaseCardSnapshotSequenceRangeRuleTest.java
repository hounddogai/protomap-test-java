package com.acme.finance.spendctl.purchasecard.snapshot;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class FallbackPurchaseCardSnapshotSequenceRangeRuleTest {
    @Test
    void flagsValuesAboveSequence() {
        FallbackPurchaseCardSnapshotSequenceRangeRule rule = new FallbackPurchaseCardSnapshotSequenceRangeRule(64, 255);
        FallbackPurchaseCardSnapshot item = FallbackPurchaseCardSnapshots.newFallbackPurchaseCardSnapshot("x", "y");
        item.setSequence(256);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}

package com.acme.finance.spendctl.purchasecard.snapshot;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class FallbackPurchaseCardSnapshotTenorDaysRangeRuleTest {
    @Test
    void flagsValuesAboveTenorDays() {
        FallbackPurchaseCardSnapshotTenorDaysRangeRule rule = new FallbackPurchaseCardSnapshotTenorDaysRangeRule(80, 3600);
        FallbackPurchaseCardSnapshot item = FallbackPurchaseCardSnapshots.newFallbackPurchaseCardSnapshot("x", "y");
        item.setTenorDays(3601);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}

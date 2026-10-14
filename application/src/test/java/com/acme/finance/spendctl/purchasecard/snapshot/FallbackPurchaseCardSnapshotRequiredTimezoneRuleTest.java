package com.acme.finance.spendctl.purchasecard.snapshot;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class FallbackPurchaseCardSnapshotRequiredTimezoneRuleTest {
    @Test
    void flagsABlankTimezone() {
        FallbackPurchaseCardSnapshotRequiredTimezoneRule rule = new FallbackPurchaseCardSnapshotRequiredTimezoneRule("fallback purchase card snapshot needs this field");
        FallbackPurchaseCardSnapshot item = FallbackPurchaseCardSnapshots.newFallbackPurchaseCardSnapshot("", "");
        item.setTimezone("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}

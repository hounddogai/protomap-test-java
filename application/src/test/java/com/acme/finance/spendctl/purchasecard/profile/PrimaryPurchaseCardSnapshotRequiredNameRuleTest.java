package com.acme.finance.spendctl.purchasecard.profile;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PrimaryPurchaseCardSnapshotRequiredNameRuleTest {
    @Test
    void flagsABlankName() {
        PrimaryPurchaseCardSnapshotRequiredNameRule rule = new PrimaryPurchaseCardSnapshotRequiredNameRule("primary purchase card snapshot needs this field");
        PrimaryPurchaseCardSnapshot item = PrimaryPurchaseCardSnapshots.newPrimaryPurchaseCardSnapshot("", "");
        item.setName("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}

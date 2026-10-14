package com.acme.finance.spendctl.purchasecard.profile;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PrimaryPurchaseCardSnapshotRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        PrimaryPurchaseCardSnapshotRequiredCodeRule rule = new PrimaryPurchaseCardSnapshotRequiredCodeRule("primary purchase card snapshot needs an entry");
        PrimaryPurchaseCardSnapshot item = PrimaryPurchaseCardSnapshots.newPrimaryPurchaseCardSnapshot("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}

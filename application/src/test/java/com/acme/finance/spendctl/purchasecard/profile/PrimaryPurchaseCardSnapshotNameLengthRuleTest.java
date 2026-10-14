package com.acme.finance.spendctl.purchasecard.profile;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PrimaryPurchaseCardSnapshotNameLengthRuleTest {
    @Test
    void flagsALongName() {
        PrimaryPurchaseCardSnapshotNameLengthRule rule = new PrimaryPurchaseCardSnapshotNameLengthRule(120);
        PrimaryPurchaseCardSnapshot item = PrimaryPurchaseCardSnapshots.newPrimaryPurchaseCardSnapshot("x", "y");
        item.setName("x".repeat(121));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setName("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}

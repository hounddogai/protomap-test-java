package com.acme.finance.spendctl.purchasecard.profile;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PrimaryPurchaseCardSnapshotCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        PrimaryPurchaseCardSnapshotCodeLengthRule rule = new PrimaryPurchaseCardSnapshotCodeLengthRule(255);
        PrimaryPurchaseCardSnapshot item = PrimaryPurchaseCardSnapshots.newPrimaryPurchaseCardSnapshot("x", "y");
        item.setCode("x".repeat(256));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}

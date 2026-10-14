package com.acme.finance.revrec.billing.billingsnapshot;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class LegacyBillingSnapshotTitleLengthRuleTest {
    @Test
    void flagsALongTitle() {
        LegacyBillingSnapshotTitleLengthRule rule = new LegacyBillingSnapshotTitleLengthRule(255);
        LegacyBillingSnapshot item = LegacyBillingSnapshots.newLegacyBillingSnapshot("x", "y");
        item.setTitle("x".repeat(256));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setTitle("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}

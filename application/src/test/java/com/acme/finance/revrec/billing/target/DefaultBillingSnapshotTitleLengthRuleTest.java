package com.acme.finance.revrec.billing.target;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class DefaultBillingSnapshotTitleLengthRuleTest {
    @Test
    void flagsALongTitle() {
        DefaultBillingSnapshotTitleLengthRule rule = new DefaultBillingSnapshotTitleLengthRule(64);
        DefaultBillingSnapshot item = DefaultBillingSnapshots.newDefaultBillingSnapshot("x", "y");
        item.setTitle("x".repeat(65));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setTitle("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}

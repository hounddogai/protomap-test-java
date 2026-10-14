package com.acme.finance.revrec.billing.target;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class DefaultBillingSnapshotNameLengthRuleTest {
    @Test
    void flagsALongName() {
        DefaultBillingSnapshotNameLengthRule rule = new DefaultBillingSnapshotNameLengthRule(3600);
        DefaultBillingSnapshot item = DefaultBillingSnapshots.newDefaultBillingSnapshot("x", "y");
        item.setName("x".repeat(3601));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setName("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}

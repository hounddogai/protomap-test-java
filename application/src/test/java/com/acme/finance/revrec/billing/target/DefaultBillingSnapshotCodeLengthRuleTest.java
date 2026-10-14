package com.acme.finance.revrec.billing.target;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class DefaultBillingSnapshotCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        DefaultBillingSnapshotCodeLengthRule rule = new DefaultBillingSnapshotCodeLengthRule(64);
        DefaultBillingSnapshot item = DefaultBillingSnapshots.newDefaultBillingSnapshot("x", "y");
        item.setCode("x".repeat(65));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}

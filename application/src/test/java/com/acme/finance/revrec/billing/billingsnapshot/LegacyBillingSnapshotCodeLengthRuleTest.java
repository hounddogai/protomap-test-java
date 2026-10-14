package com.acme.finance.revrec.billing.billingsnapshot;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class LegacyBillingSnapshotCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        LegacyBillingSnapshotCodeLengthRule rule = new LegacyBillingSnapshotCodeLengthRule(86400);
        LegacyBillingSnapshot item = LegacyBillingSnapshots.newLegacyBillingSnapshot("x", "y");
        item.setCode("x".repeat(86401));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}

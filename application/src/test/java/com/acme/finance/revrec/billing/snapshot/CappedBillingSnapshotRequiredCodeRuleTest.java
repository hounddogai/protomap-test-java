package com.acme.finance.revrec.billing.snapshot;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class CappedBillingSnapshotRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        CappedBillingSnapshotRequiredCodeRule rule = new CappedBillingSnapshotRequiredCodeRule("capped billing snapshot needs a value");
        CappedBillingSnapshot item = CappedBillingSnapshots.newCappedBillingSnapshot("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}

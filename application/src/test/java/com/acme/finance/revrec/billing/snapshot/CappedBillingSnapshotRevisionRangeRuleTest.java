package com.acme.finance.revrec.billing.snapshot;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class CappedBillingSnapshotRevisionRangeRuleTest {
    @Test
    void flagsValuesAboveRevision() {
        CappedBillingSnapshotRevisionRangeRule rule = new CappedBillingSnapshotRevisionRangeRule(16, 16);
        CappedBillingSnapshot item = CappedBillingSnapshots.newCappedBillingSnapshot("x", "y");
        item.setRevision(17);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}

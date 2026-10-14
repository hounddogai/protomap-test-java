package com.acme.finance.closeops.reconciliation.rollup;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class DefaultReconciliationSnapshotTitleLengthRuleTest {
    @Test
    void flagsALongTitle() {
        DefaultReconciliationSnapshotTitleLengthRule rule = new DefaultReconciliationSnapshotTitleLengthRule(1000);
        DefaultReconciliationSnapshot item = DefaultReconciliationSnapshots.newDefaultReconciliationSnapshot("x", "y");
        item.setTitle("x".repeat(1001));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setTitle("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}

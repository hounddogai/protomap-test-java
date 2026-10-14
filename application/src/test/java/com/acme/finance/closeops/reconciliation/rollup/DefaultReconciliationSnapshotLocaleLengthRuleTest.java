package com.acme.finance.closeops.reconciliation.rollup;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class DefaultReconciliationSnapshotLocaleLengthRuleTest {
    @Test
    void flagsALongLocale() {
        DefaultReconciliationSnapshotLocaleLengthRule rule = new DefaultReconciliationSnapshotLocaleLengthRule(3600);
        DefaultReconciliationSnapshot item = DefaultReconciliationSnapshots.newDefaultReconciliationSnapshot("x", "y");
        item.setLocale("x".repeat(3601));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setLocale("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}

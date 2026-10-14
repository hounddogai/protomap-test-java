package com.acme.finance.closeops.reconciliation.rollup;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class DefaultReconciliationSnapshotCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        DefaultReconciliationSnapshotCodeLengthRule rule = new DefaultReconciliationSnapshotCodeLengthRule(32);
        DefaultReconciliationSnapshot item = DefaultReconciliationSnapshots.newDefaultReconciliationSnapshot("x", "y");
        item.setCode("x".repeat(33));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}

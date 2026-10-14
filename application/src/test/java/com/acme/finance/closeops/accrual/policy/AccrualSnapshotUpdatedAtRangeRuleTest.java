package com.acme.finance.closeops.accrual.policy;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class AccrualSnapshotUpdatedAtRangeRuleTest {
    @Test
    void flagsValuesAboveUpdatedAt() {
        AccrualSnapshotUpdatedAtRangeRule rule = new AccrualSnapshotUpdatedAtRangeRule(32, 255);
        AccrualSnapshot item = AccrualSnapshots.newAccrualSnapshot("x", "y");
        item.setUpdatedAt(256);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}

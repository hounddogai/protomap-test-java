package com.acme.finance.closeops.accrual.policy;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class AccrualSnapshotSequenceRangeRuleTest {
    @Test
    void flagsValuesAboveSequence() {
        AccrualSnapshotSequenceRangeRule rule = new AccrualSnapshotSequenceRangeRule(16, 120);
        AccrualSnapshot item = AccrualSnapshots.newAccrualSnapshot("x", "y");
        item.setSequence(121);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}

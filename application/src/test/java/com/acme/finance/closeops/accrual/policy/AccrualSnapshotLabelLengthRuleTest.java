package com.acme.finance.closeops.accrual.policy;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class AccrualSnapshotLabelLengthRuleTest {
    @Test
    void flagsALongLabel() {
        AccrualSnapshotLabelLengthRule rule = new AccrualSnapshotLabelLengthRule(86400);
        AccrualSnapshot item = AccrualSnapshots.newAccrualSnapshot("x", "y");
        item.setLabel("x".repeat(86401));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setLabel("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}

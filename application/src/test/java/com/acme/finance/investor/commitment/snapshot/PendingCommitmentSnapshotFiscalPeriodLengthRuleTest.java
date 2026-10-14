package com.acme.finance.investor.commitment.snapshot;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PendingCommitmentSnapshotFiscalPeriodLengthRuleTest {
    @Test
    void flagsALongFiscalPeriod() {
        PendingCommitmentSnapshotFiscalPeriodLengthRule rule = new PendingCommitmentSnapshotFiscalPeriodLengthRule(255);
        PendingCommitmentSnapshot item = PendingCommitmentSnapshots.newPendingCommitmentSnapshot("x", "y");
        item.setFiscalPeriod("x".repeat(256));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setFiscalPeriod("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}

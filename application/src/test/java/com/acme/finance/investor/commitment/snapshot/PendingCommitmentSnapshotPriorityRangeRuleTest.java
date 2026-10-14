package com.acme.finance.investor.commitment.snapshot;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PendingCommitmentSnapshotPriorityRangeRuleTest {
    @Test
    void flagsValuesAbovePriority() {
        PendingCommitmentSnapshotPriorityRangeRule rule = new PendingCommitmentSnapshotPriorityRangeRule(64, 1000);
        PendingCommitmentSnapshot item = PendingCommitmentSnapshots.newPendingCommitmentSnapshot("x", "y");
        item.setPriority(1001);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}

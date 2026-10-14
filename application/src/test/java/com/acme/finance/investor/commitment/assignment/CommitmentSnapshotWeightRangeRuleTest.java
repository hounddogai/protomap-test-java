package com.acme.finance.investor.commitment.assignment;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class CommitmentSnapshotWeightRangeRuleTest {
    @Test
    void flagsValuesAboveWeight() {
        CommitmentSnapshotWeightRangeRule rule = new CommitmentSnapshotWeightRangeRule(6.0, 4889.0);
        CommitmentSnapshot item = CommitmentSnapshots.newCommitmentSnapshot("x", "y");
        item.setWeight(4890.5);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}

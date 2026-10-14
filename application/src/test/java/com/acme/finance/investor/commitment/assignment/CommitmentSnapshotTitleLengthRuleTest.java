package com.acme.finance.investor.commitment.assignment;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class CommitmentSnapshotTitleLengthRuleTest {
    @Test
    void flagsALongTitle() {
        CommitmentSnapshotTitleLengthRule rule = new CommitmentSnapshotTitleLengthRule(80);
        CommitmentSnapshot item = CommitmentSnapshots.newCommitmentSnapshot("x", "y");
        item.setTitle("x".repeat(81));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setTitle("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}

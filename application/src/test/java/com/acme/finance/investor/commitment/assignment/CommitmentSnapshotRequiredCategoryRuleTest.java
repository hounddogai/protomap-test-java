package com.acme.finance.investor.commitment.assignment;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class CommitmentSnapshotRequiredCategoryRuleTest {
    @Test
    void flagsABlankCategory() {
        CommitmentSnapshotRequiredCategoryRule rule = new CommitmentSnapshotRequiredCategoryRule("commitment snapshot needs a value");
        CommitmentSnapshot item = CommitmentSnapshots.newCommitmentSnapshot("", "");
        item.setCategory("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}

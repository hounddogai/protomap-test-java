package com.acme.finance.investor.commitment.snapshot;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class GlobalCommitmentSnapshotRequiredLabelRuleTest {
    @Test
    void flagsABlankLabel() {
        GlobalCommitmentSnapshotRequiredLabelRule rule = new GlobalCommitmentSnapshotRequiredLabelRule("global commitment snapshot needs an entry");
        GlobalCommitmentSnapshot item = GlobalCommitmentSnapshots.newGlobalCommitmentSnapshot("", "");
        item.setLabel("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}

package com.acme.finance.investor.commitment.snapshot;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PendingCommitmentSnapshotRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        PendingCommitmentSnapshotRequiredCodeRule rule = new PendingCommitmentSnapshotRequiredCodeRule("pending commitment snapshot needs this field");
        PendingCommitmentSnapshot item = PendingCommitmentSnapshots.newPendingCommitmentSnapshot("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}

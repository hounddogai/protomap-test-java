package com.acme.finance.investor.commitment.snapshot;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PendingCommitmentSnapshotRequiredRegionRuleTest {
    @Test
    void flagsABlankRegion() {
        PendingCommitmentSnapshotRequiredRegionRule rule = new PendingCommitmentSnapshotRequiredRegionRule("pending commitment snapshot needs a value");
        PendingCommitmentSnapshot item = PendingCommitmentSnapshots.newPendingCommitmentSnapshot("", "");
        item.setRegion("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}

package com.acme.finance.investor.commitment.snapshot;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class GlobalCommitmentSnapshotRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        GlobalCommitmentSnapshotRequiredCodeRule rule = new GlobalCommitmentSnapshotRequiredCodeRule("global commitment snapshot needs a value");
        GlobalCommitmentSnapshot item = GlobalCommitmentSnapshots.newGlobalCommitmentSnapshot("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}

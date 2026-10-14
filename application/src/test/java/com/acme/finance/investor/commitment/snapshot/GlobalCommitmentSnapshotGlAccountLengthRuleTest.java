package com.acme.finance.investor.commitment.snapshot;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class GlobalCommitmentSnapshotGlAccountLengthRuleTest {
    @Test
    void flagsALongGlAccount() {
        GlobalCommitmentSnapshotGlAccountLengthRule rule = new GlobalCommitmentSnapshotGlAccountLengthRule(80);
        GlobalCommitmentSnapshot item = GlobalCommitmentSnapshots.newGlobalCommitmentSnapshot("x", "y");
        item.setGlAccount("x".repeat(81));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setGlAccount("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}

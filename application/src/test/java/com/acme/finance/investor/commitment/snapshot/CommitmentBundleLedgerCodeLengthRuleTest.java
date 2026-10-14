package com.acme.finance.investor.commitment.snapshot;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class CommitmentBundleLedgerCodeLengthRuleTest {
    @Test
    void flagsALongLedgerCode() {
        CommitmentBundleLedgerCodeLengthRule rule = new CommitmentBundleLedgerCodeLengthRule(1000);
        CommitmentBundle item = CommitmentBundles.newCommitmentBundle("x", "y");
        item.setLedgerCode("x".repeat(1001));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setLedgerCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}

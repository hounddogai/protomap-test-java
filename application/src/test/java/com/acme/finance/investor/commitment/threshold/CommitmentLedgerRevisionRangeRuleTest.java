package com.acme.finance.investor.commitment.threshold;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class CommitmentLedgerRevisionRangeRuleTest {
    @Test
    void flagsValuesAboveRevision() {
        CommitmentLedgerRevisionRangeRule rule = new CommitmentLedgerRevisionRangeRule(32, 1000);
        CommitmentLedger item = CommitmentLedgers.newCommitmentLedger("x", "y");
        item.setRevision(1001);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}

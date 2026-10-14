package com.acme.finance.investor.commitment.threshold;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class CommitmentLedgerRequiredTitleRuleTest {
    @Test
    void flagsABlankTitle() {
        CommitmentLedgerRequiredTitleRule rule = new CommitmentLedgerRequiredTitleRule("commitment ledger needs this field");
        CommitmentLedger item = CommitmentLedgers.newCommitmentLedger("", "");
        item.setTitle("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}

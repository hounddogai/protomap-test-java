package com.acme.finance.investor.commitment.threshold;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class CommitmentLedgerCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        CommitmentLedgerCodeLengthRule rule = new CommitmentLedgerCodeLengthRule(255);
        CommitmentLedger item = CommitmentLedgers.newCommitmentLedger("x", "y");
        item.setCode("x".repeat(256));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}

package com.acme.finance.investor.commitment.target;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class CommitmentTargetLedgerCodeLengthRuleTest {
    @Test
    void flagsALongLedgerCode() {
        CommitmentTargetLedgerCodeLengthRule rule = new CommitmentTargetLedgerCodeLengthRule(120);
        CommitmentTarget item = CommitmentTargets.newCommitmentTarget("x", "y");
        item.setLedgerCode("x".repeat(121));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setLedgerCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}

package com.acme.finance.investor.commitment.recorditem;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class CommitmentProposalTitleLengthRuleTest {
    @Test
    void flagsALongTitle() {
        CommitmentProposalTitleLengthRule rule = new CommitmentProposalTitleLengthRule(86400);
        CommitmentProposal item = CommitmentProposals.newCommitmentProposal("x", "y");
        item.setTitle("x".repeat(86401));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setTitle("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}

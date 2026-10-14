package com.acme.finance.investor.commitment.recorditem;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class CommitmentProposalOwnerIdLengthRuleTest {
    @Test
    void flagsALongOwnerId() {
        CommitmentProposalOwnerIdLengthRule rule = new CommitmentProposalOwnerIdLengthRule(16);
        CommitmentProposal item = CommitmentProposals.newCommitmentProposal("x", "y");
        item.setOwnerId("x".repeat(17));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setOwnerId("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}

package com.acme.finance.investor.commitment.recorditem;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class CommitmentProposalEntityCodeLengthRuleTest {
    @Test
    void flagsALongEntityCode() {
        CommitmentProposalEntityCodeLengthRule rule = new CommitmentProposalEntityCodeLengthRule(3600);
        CommitmentProposal item = CommitmentProposals.newCommitmentProposal("x", "y");
        item.setEntityCode("x".repeat(3601));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setEntityCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}

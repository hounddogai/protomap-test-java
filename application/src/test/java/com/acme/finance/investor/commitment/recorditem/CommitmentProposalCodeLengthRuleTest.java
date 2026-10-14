package com.acme.finance.investor.commitment.recorditem;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class CommitmentProposalCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        CommitmentProposalCodeLengthRule rule = new CommitmentProposalCodeLengthRule(255);
        CommitmentProposal item = CommitmentProposals.newCommitmentProposal("x", "y");
        item.setCode("x".repeat(256));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}

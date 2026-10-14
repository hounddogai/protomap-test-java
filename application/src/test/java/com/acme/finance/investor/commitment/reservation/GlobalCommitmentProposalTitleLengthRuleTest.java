package com.acme.finance.investor.commitment.reservation;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class GlobalCommitmentProposalTitleLengthRuleTest {
    @Test
    void flagsALongTitle() {
        GlobalCommitmentProposalTitleLengthRule rule = new GlobalCommitmentProposalTitleLengthRule(80);
        GlobalCommitmentProposal item = GlobalCommitmentProposals.newGlobalCommitmentProposal("x", "y");
        item.setTitle("x".repeat(81));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setTitle("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}

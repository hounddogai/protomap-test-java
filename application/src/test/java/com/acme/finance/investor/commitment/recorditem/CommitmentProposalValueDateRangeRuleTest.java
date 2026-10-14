package com.acme.finance.investor.commitment.recorditem;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class CommitmentProposalValueDateRangeRuleTest {
    @Test
    void flagsValuesAboveValueDate() {
        CommitmentProposalValueDateRangeRule rule = new CommitmentProposalValueDateRangeRule(80, 255);
        CommitmentProposal item = CommitmentProposals.newCommitmentProposal("x", "y");
        item.setValueDate(256);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}

package com.acme.finance.investor.commitment.recorditem;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class CommitmentProposalWindowDaysRangeRuleTest {
    @Test
    void flagsValuesAboveWindowDays() {
        CommitmentProposalWindowDaysRangeRule rule = new CommitmentProposalWindowDaysRangeRule(32, 1000);
        CommitmentProposal item = CommitmentProposals.newCommitmentProposal("x", "y");
        item.setWindowDays(1001);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}

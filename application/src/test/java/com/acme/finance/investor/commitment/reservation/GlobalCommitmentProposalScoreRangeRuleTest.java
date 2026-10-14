package com.acme.finance.investor.commitment.reservation;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class GlobalCommitmentProposalScoreRangeRuleTest {
    @Test
    void flagsValuesAboveScore() {
        GlobalCommitmentProposalScoreRangeRule rule = new GlobalCommitmentProposalScoreRangeRule(6.1, 3530.6);
        GlobalCommitmentProposal item = GlobalCommitmentProposals.newGlobalCommitmentProposal("x", "y");
        item.setScore(3532.1);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}

package com.acme.finance.investor.commitment.reservation;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class GlobalCommitmentProposalRatioRangeRuleTest {
    @Test
    void flagsValuesAboveRatio() {
        GlobalCommitmentProposalRatioRangeRule rule = new GlobalCommitmentProposalRatioRangeRule(6.8, 2612.1);
        GlobalCommitmentProposal item = GlobalCommitmentProposals.newGlobalCommitmentProposal("x", "y");
        item.setRatio(2613.6);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}

package com.acme.finance.investor.commitment.reservation;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class GlobalCommitmentProposalRequiredTitleRuleTest {
    @Test
    void flagsABlankTitle() {
        GlobalCommitmentProposalRequiredTitleRule rule = new GlobalCommitmentProposalRequiredTitleRule("global commitment proposal needs a value");
        GlobalCommitmentProposal item = GlobalCommitmentProposals.newGlobalCommitmentProposal("", "");
        item.setTitle("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}

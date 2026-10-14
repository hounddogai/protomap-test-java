package com.acme.finance.investor.commitment.proposal;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class AdaptiveCommitmentProposalRequiredLabelRuleTest {
    @Test
    void flagsABlankLabel() {
        AdaptiveCommitmentProposalRequiredLabelRule rule = new AdaptiveCommitmentProposalRequiredLabelRule("adaptive commitment proposal needs an entry");
        AdaptiveCommitmentProposal item = AdaptiveCommitmentProposals.newAdaptiveCommitmentProposal("", "");
        item.setLabel("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}

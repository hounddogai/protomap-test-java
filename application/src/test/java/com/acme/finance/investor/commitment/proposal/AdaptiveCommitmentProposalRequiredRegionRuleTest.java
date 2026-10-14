package com.acme.finance.investor.commitment.proposal;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class AdaptiveCommitmentProposalRequiredRegionRuleTest {
    @Test
    void flagsABlankRegion() {
        AdaptiveCommitmentProposalRequiredRegionRule rule = new AdaptiveCommitmentProposalRequiredRegionRule("adaptive commitment proposal needs an entry");
        AdaptiveCommitmentProposal item = AdaptiveCommitmentProposals.newAdaptiveCommitmentProposal("", "");
        item.setRegion("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}

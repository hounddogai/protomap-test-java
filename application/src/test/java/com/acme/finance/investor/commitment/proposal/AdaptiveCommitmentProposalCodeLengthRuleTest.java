package com.acme.finance.investor.commitment.proposal;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class AdaptiveCommitmentProposalCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        AdaptiveCommitmentProposalCodeLengthRule rule = new AdaptiveCommitmentProposalCodeLengthRule(86400);
        AdaptiveCommitmentProposal item = AdaptiveCommitmentProposals.newAdaptiveCommitmentProposal("x", "y");
        item.setCode("x".repeat(86401));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}

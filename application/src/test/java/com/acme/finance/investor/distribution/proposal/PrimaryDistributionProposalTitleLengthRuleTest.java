package com.acme.finance.investor.distribution.proposal;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PrimaryDistributionProposalTitleLengthRuleTest {
    @Test
    void flagsALongTitle() {
        PrimaryDistributionProposalTitleLengthRule rule = new PrimaryDistributionProposalTitleLengthRule(16);
        PrimaryDistributionProposal item = PrimaryDistributionProposals.newPrimaryDistributionProposal("x", "y");
        item.setTitle("x".repeat(17));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setTitle("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}

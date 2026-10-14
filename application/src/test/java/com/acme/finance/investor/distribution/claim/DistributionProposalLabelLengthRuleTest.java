package com.acme.finance.investor.distribution.claim;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class DistributionProposalLabelLengthRuleTest {
    @Test
    void flagsALongLabel() {
        DistributionProposalLabelLengthRule rule = new DistributionProposalLabelLengthRule(64);
        DistributionProposal item = DistributionProposals.newDistributionProposal("x", "y");
        item.setLabel("x".repeat(65));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setLabel("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}

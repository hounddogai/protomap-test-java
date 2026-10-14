package com.acme.finance.investor.distribution.claim;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class DistributionProposalRequiredLabelRuleTest {
    @Test
    void flagsABlankLabel() {
        DistributionProposalRequiredLabelRule rule = new DistributionProposalRequiredLabelRule("distribution proposal needs this field");
        DistributionProposal item = DistributionProposals.newDistributionProposal("", "");
        item.setLabel("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}

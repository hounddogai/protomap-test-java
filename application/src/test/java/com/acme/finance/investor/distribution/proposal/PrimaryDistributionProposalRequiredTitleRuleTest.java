package com.acme.finance.investor.distribution.proposal;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PrimaryDistributionProposalRequiredTitleRuleTest {
    @Test
    void flagsABlankTitle() {
        PrimaryDistributionProposalRequiredTitleRule rule = new PrimaryDistributionProposalRequiredTitleRule("primary distribution proposal needs this field");
        PrimaryDistributionProposal item = PrimaryDistributionProposals.newPrimaryDistributionProposal("", "");
        item.setTitle("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}

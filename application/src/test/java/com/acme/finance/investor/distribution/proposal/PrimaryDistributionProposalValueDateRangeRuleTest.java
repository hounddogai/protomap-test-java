package com.acme.finance.investor.distribution.proposal;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PrimaryDistributionProposalValueDateRangeRuleTest {
    @Test
    void flagsValuesAboveValueDate() {
        PrimaryDistributionProposalValueDateRangeRule rule = new PrimaryDistributionProposalValueDateRangeRule(32, 64);
        PrimaryDistributionProposal item = PrimaryDistributionProposals.newPrimaryDistributionProposal("x", "y");
        item.setValueDate(65);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}

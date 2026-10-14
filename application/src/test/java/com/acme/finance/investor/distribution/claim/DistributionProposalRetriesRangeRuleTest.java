package com.acme.finance.investor.distribution.claim;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class DistributionProposalRetriesRangeRuleTest {
    @Test
    void flagsValuesAboveRetries() {
        DistributionProposalRetriesRangeRule rule = new DistributionProposalRetriesRangeRule(16, 64);
        DistributionProposal item = DistributionProposals.newDistributionProposal("x", "y");
        item.setRetries(65);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}

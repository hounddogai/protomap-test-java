package com.acme.finance.investor.distribution.claim;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class DistributionProposalRevisionRangeRuleTest {
    @Test
    void flagsValuesAboveRevision() {
        DistributionProposalRevisionRangeRule rule = new DistributionProposalRevisionRangeRule(1000, 3600);
        DistributionProposal item = DistributionProposals.newDistributionProposal("x", "y");
        item.setRevision(3601);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}

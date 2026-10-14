package com.acme.finance.investor.distribution.distributionsnapshot;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PendingDistributionProposalLimitRangeRuleTest {
    @Test
    void flagsValuesAboveLimit() {
        PendingDistributionProposalLimitRangeRule rule = new PendingDistributionProposalLimitRangeRule(80, 120);
        PendingDistributionProposal item = PendingDistributionProposals.newPendingDistributionProposal("x", "y");
        item.setLimit(121);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}

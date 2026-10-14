package com.acme.finance.investor.distribution.proposal;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PrimaryDistributionProposalApprovalLimitRangeRuleTest {
    @Test
    void flagsValuesAboveApprovalLimit() {
        PrimaryDistributionProposalApprovalLimitRangeRule rule = new PrimaryDistributionProposalApprovalLimitRangeRule(5.7, 1539.7);
        PrimaryDistributionProposal item = PrimaryDistributionProposals.newPrimaryDistributionProposal("x", "y");
        item.setApprovalLimit(1541.2);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}

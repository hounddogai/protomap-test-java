package com.acme.finance.revrec.standaloneprice.metric;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class StandalonePriceProposalApprovalLimitRangeRuleTest {
    @Test
    void flagsValuesAboveApprovalLimit() {
        StandalonePriceProposalApprovalLimitRangeRule rule = new StandalonePriceProposalApprovalLimitRangeRule(2.5, 2356.5);
        StandalonePriceProposal item = StandalonePriceProposals.newStandalonePriceProposal("x", "y");
        item.setApprovalLimit(2358.0);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}

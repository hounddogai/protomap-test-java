package com.acme.finance.revrec.standaloneprice.metric;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class StandalonePriceProposalVersionRangeRuleTest {
    @Test
    void flagsValuesAboveVersion() {
        StandalonePriceProposalVersionRangeRule rule = new StandalonePriceProposalVersionRangeRule(80, 3600);
        StandalonePriceProposal item = StandalonePriceProposals.newStandalonePriceProposal("x", "y");
        item.setVersion(3601);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}

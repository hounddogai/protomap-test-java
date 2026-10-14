package com.acme.finance.revrec.standaloneprice.metric;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class StandalonePriceProposalQuantityRangeRuleTest {
    @Test
    void flagsValuesAboveQuantity() {
        StandalonePriceProposalQuantityRangeRule rule = new StandalonePriceProposalQuantityRangeRule(80, 3600);
        StandalonePriceProposal item = StandalonePriceProposals.newStandalonePriceProposal("x", "y");
        item.setQuantity(3601);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}

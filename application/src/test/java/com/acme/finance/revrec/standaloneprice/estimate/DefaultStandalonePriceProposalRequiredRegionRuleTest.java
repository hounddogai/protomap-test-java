package com.acme.finance.revrec.standaloneprice.estimate;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class DefaultStandalonePriceProposalRequiredRegionRuleTest {
    @Test
    void flagsABlankRegion() {
        DefaultStandalonePriceProposalRequiredRegionRule rule = new DefaultStandalonePriceProposalRequiredRegionRule("default standalone price proposal needs a value");
        DefaultStandalonePriceProposal item = DefaultStandalonePriceProposals.newDefaultStandalonePriceProposal("", "");
        item.setRegion("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}

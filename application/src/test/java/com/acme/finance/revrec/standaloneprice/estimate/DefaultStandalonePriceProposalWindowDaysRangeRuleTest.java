package com.acme.finance.revrec.standaloneprice.estimate;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class DefaultStandalonePriceProposalWindowDaysRangeRuleTest {
    @Test
    void flagsValuesAboveWindowDays() {
        DefaultStandalonePriceProposalWindowDaysRangeRule rule = new DefaultStandalonePriceProposalWindowDaysRangeRule(80, 3600);
        DefaultStandalonePriceProposal item = DefaultStandalonePriceProposals.newDefaultStandalonePriceProposal("x", "y");
        item.setWindowDays(3601);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}

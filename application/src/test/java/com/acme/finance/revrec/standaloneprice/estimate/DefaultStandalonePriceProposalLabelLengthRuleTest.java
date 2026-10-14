package com.acme.finance.revrec.standaloneprice.estimate;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class DefaultStandalonePriceProposalLabelLengthRuleTest {
    @Test
    void flagsALongLabel() {
        DefaultStandalonePriceProposalLabelLengthRule rule = new DefaultStandalonePriceProposalLabelLengthRule(64);
        DefaultStandalonePriceProposal item = DefaultStandalonePriceProposals.newDefaultStandalonePriceProposal("x", "y");
        item.setLabel("x".repeat(65));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setLabel("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}

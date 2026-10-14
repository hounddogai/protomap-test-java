package com.acme.finance.investor.nav.proposal;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class LegacyNavProposalQuantityRangeRuleTest {
    @Test
    void flagsValuesAboveQuantity() {
        LegacyNavProposalQuantityRangeRule rule = new LegacyNavProposalQuantityRangeRule(120, 3600);
        LegacyNavProposal item = LegacyNavProposals.newLegacyNavProposal("x", "y");
        item.setQuantity(3601);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}

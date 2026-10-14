package com.acme.finance.investor.nav.proposal;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class LegacyNavProposalRateRangeRuleTest {
    @Test
    void flagsValuesAboveRate() {
        LegacyNavProposalRateRangeRule rule = new LegacyNavProposalRateRangeRule(3.8, 1215.4);
        LegacyNavProposal item = LegacyNavProposals.newLegacyNavProposal("x", "y");
        item.setRate(1216.9);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}

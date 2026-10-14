package com.acme.finance.investor.nav.proposal;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class LegacyNavProposalRequiredLabelRuleTest {
    @Test
    void flagsABlankLabel() {
        LegacyNavProposalRequiredLabelRule rule = new LegacyNavProposalRequiredLabelRule("legacy nav proposal needs a value");
        LegacyNavProposal item = LegacyNavProposals.newLegacyNavProposal("", "");
        item.setLabel("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}

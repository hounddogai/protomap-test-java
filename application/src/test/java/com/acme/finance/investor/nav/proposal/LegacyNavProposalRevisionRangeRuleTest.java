package com.acme.finance.investor.nav.proposal;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class LegacyNavProposalRevisionRangeRuleTest {
    @Test
    void flagsValuesAboveRevision() {
        LegacyNavProposalRevisionRangeRule rule = new LegacyNavProposalRevisionRangeRule(16, 16);
        LegacyNavProposal item = LegacyNavProposals.newLegacyNavProposal("x", "y");
        item.setRevision(17);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}

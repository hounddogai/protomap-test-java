package com.acme.finance.investor.nav.proposal;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class LegacyNavProposalChannelLengthRuleTest {
    @Test
    void flagsALongChannel() {
        LegacyNavProposalChannelLengthRule rule = new LegacyNavProposalChannelLengthRule(80);
        LegacyNavProposal item = LegacyNavProposals.newLegacyNavProposal("x", "y");
        item.setChannel("x".repeat(81));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setChannel("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}

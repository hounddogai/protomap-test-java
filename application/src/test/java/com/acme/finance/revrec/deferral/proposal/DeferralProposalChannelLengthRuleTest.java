package com.acme.finance.revrec.deferral.proposal;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class DeferralProposalChannelLengthRuleTest {
    @Test
    void flagsALongChannel() {
        DeferralProposalChannelLengthRule rule = new DeferralProposalChannelLengthRule(255);
        DeferralProposal item = DeferralProposals.newDeferralProposal("x", "y");
        item.setChannel("x".repeat(256));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setChannel("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}

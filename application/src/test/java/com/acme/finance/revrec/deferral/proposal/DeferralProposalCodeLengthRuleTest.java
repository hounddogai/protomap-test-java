package com.acme.finance.revrec.deferral.proposal;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class DeferralProposalCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        DeferralProposalCodeLengthRule rule = new DeferralProposalCodeLengthRule(255);
        DeferralProposal item = DeferralProposals.newDeferralProposal("x", "y");
        item.setCode("x".repeat(256));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}

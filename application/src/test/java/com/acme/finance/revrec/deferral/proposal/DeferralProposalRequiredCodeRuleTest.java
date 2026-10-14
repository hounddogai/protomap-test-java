package com.acme.finance.revrec.deferral.proposal;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class DeferralProposalRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        DeferralProposalRequiredCodeRule rule = new DeferralProposalRequiredCodeRule("deferral proposal needs this field");
        DeferralProposal item = DeferralProposals.newDeferralProposal("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}

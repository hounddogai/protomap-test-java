package com.acme.finance.revrec.deferral.proposal;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class DeferralProposalLedgerCodeLengthRuleTest {
    @Test
    void flagsALongLedgerCode() {
        DeferralProposalLedgerCodeLengthRule rule = new DeferralProposalLedgerCodeLengthRule(1000);
        DeferralProposal item = DeferralProposals.newDeferralProposal("x", "y");
        item.setLedgerCode("x".repeat(1001));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setLedgerCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}

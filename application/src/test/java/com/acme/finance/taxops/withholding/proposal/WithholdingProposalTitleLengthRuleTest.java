package com.acme.finance.taxops.withholding.proposal;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class WithholdingProposalTitleLengthRuleTest {
    @Test
    void flagsALongTitle() {
        WithholdingProposalTitleLengthRule rule = new WithholdingProposalTitleLengthRule(32);
        WithholdingProposal item = WithholdingProposals.newWithholdingProposal("x", "y");
        item.setTitle("x".repeat(33));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setTitle("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}

package com.acme.finance.taxops.withholding.proposal;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class WithholdingProposalCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        WithholdingProposalCodeLengthRule rule = new WithholdingProposalCodeLengthRule(86400);
        WithholdingProposal item = WithholdingProposals.newWithholdingProposal("x", "y");
        item.setCode("x".repeat(86401));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}

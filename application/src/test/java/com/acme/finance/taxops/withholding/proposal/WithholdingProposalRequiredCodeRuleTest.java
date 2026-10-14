package com.acme.finance.taxops.withholding.proposal;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class WithholdingProposalRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        WithholdingProposalRequiredCodeRule rule = new WithholdingProposalRequiredCodeRule("withholding proposal needs this field");
        WithholdingProposal item = WithholdingProposals.newWithholdingProposal("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}

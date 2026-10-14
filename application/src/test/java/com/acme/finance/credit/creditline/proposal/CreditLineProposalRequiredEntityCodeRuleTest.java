package com.acme.finance.credit.creditline.proposal;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class CreditLineProposalRequiredEntityCodeRuleTest {
    @Test
    void flagsABlankEntityCode() {
        CreditLineProposalRequiredEntityCodeRule rule = new CreditLineProposalRequiredEntityCodeRule("credit line proposal needs an entry");
        CreditLineProposal item = CreditLineProposals.newCreditLineProposal("", "");
        item.setEntityCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}

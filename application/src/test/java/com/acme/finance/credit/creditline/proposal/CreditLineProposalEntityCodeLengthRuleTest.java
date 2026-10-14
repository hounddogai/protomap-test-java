package com.acme.finance.credit.creditline.proposal;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class CreditLineProposalEntityCodeLengthRuleTest {
    @Test
    void flagsALongEntityCode() {
        CreditLineProposalEntityCodeLengthRule rule = new CreditLineProposalEntityCodeLengthRule(80);
        CreditLineProposal item = CreditLineProposals.newCreditLineProposal("x", "y");
        item.setEntityCode("x".repeat(81));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setEntityCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}

package com.acme.finance.credit.creditline.proposal;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class CreditLineProposalRequiredTitleRuleTest {
    @Test
    void flagsABlankTitle() {
        CreditLineProposalRequiredTitleRule rule = new CreditLineProposalRequiredTitleRule("credit line proposal needs a value");
        CreditLineProposal item = CreditLineProposals.newCreditLineProposal("", "");
        item.setTitle("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}

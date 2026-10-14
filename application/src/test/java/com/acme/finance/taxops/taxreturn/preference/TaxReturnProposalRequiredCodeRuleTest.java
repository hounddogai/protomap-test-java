package com.acme.finance.taxops.taxreturn.preference;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class TaxReturnProposalRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        TaxReturnProposalRequiredCodeRule rule = new TaxReturnProposalRequiredCodeRule("tax return proposal needs an entry");
        TaxReturnProposal item = TaxReturnProposals.newTaxReturnProposal("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}

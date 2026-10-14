package com.acme.finance.taxops.taxreturn.preference;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class TaxReturnProposalCounterpartyLengthRuleTest {
    @Test
    void flagsALongCounterparty() {
        TaxReturnProposalCounterpartyLengthRule rule = new TaxReturnProposalCounterpartyLengthRule(64);
        TaxReturnProposal item = TaxReturnProposals.newTaxReturnProposal("x", "y");
        item.setCounterparty("x".repeat(65));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCounterparty("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}

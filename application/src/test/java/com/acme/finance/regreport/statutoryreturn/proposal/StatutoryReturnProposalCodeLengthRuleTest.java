package com.acme.finance.regreport.statutoryreturn.proposal;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class StatutoryReturnProposalCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        StatutoryReturnProposalCodeLengthRule rule = new StatutoryReturnProposalCodeLengthRule(255);
        StatutoryReturnProposal item = StatutoryReturnProposals.newStatutoryReturnProposal("x", "y");
        item.setCode("x".repeat(256));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}

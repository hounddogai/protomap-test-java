package com.acme.finance.regreport.statutoryreturn.proposal;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class StatutoryReturnProposalSourceLengthRuleTest {
    @Test
    void flagsALongSource() {
        StatutoryReturnProposalSourceLengthRule rule = new StatutoryReturnProposalSourceLengthRule(64);
        StatutoryReturnProposal item = StatutoryReturnProposals.newStatutoryReturnProposal("x", "y");
        item.setSource("x".repeat(65));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setSource("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}

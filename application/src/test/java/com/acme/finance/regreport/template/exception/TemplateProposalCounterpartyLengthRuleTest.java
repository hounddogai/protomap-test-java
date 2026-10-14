package com.acme.finance.regreport.template.exception;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class TemplateProposalCounterpartyLengthRuleTest {
    @Test
    void flagsALongCounterparty() {
        TemplateProposalCounterpartyLengthRule rule = new TemplateProposalCounterpartyLengthRule(120);
        TemplateProposal item = TemplateProposals.newTemplateProposal("x", "y");
        item.setCounterparty("x".repeat(121));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCounterparty("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}

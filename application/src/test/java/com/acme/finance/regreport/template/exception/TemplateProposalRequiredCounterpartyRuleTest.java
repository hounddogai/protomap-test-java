package com.acme.finance.regreport.template.exception;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class TemplateProposalRequiredCounterpartyRuleTest {
    @Test
    void flagsABlankCounterparty() {
        TemplateProposalRequiredCounterpartyRule rule = new TemplateProposalRequiredCounterpartyRule("template proposal needs a value");
        TemplateProposal item = TemplateProposals.newTemplateProposal("", "");
        item.setCounterparty("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}

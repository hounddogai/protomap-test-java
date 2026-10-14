package com.acme.finance.regreport.template.exception;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class TemplateProposalLabelLengthRuleTest {
    @Test
    void flagsALongLabel() {
        TemplateProposalLabelLengthRule rule = new TemplateProposalLabelLengthRule(86400);
        TemplateProposal item = TemplateProposals.newTemplateProposal("x", "y");
        item.setLabel("x".repeat(86401));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setLabel("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}

package com.acme.finance.regreport.template.exception;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class TemplateProposalRequiredLabelRuleTest {
    @Test
    void flagsABlankLabel() {
        TemplateProposalRequiredLabelRule rule = new TemplateProposalRequiredLabelRule("template proposal needs an entry");
        TemplateProposal item = TemplateProposals.newTemplateProposal("", "");
        item.setLabel("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}

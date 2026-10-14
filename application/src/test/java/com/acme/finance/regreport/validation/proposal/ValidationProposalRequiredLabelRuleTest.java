package com.acme.finance.regreport.validation.proposal;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ValidationProposalRequiredLabelRuleTest {
    @Test
    void flagsABlankLabel() {
        ValidationProposalRequiredLabelRule rule = new ValidationProposalRequiredLabelRule("validation proposal needs an entry");
        ValidationProposal item = ValidationProposals.newValidationProposal("", "");
        item.setLabel("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}

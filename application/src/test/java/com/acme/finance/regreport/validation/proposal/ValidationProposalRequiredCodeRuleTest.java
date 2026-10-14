package com.acme.finance.regreport.validation.proposal;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ValidationProposalRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        ValidationProposalRequiredCodeRule rule = new ValidationProposalRequiredCodeRule("validation proposal needs a value");
        ValidationProposal item = ValidationProposals.newValidationProposal("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}

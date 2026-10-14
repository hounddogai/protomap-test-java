package com.acme.finance.regreport.validation.proposal;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ValidationProposalContactEmailLengthRuleTest {
    @Test
    void flagsALongContactEmail() {
        ValidationProposalContactEmailLengthRule rule = new ValidationProposalContactEmailLengthRule(86400);
        ValidationProposal item = ValidationProposals.newValidationProposal("x", "y");
        item.setContactEmail("x".repeat(86401));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setContactEmail("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}

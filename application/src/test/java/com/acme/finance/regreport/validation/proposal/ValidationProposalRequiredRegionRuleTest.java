package com.acme.finance.regreport.validation.proposal;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ValidationProposalRequiredRegionRuleTest {
    @Test
    void flagsABlankRegion() {
        ValidationProposalRequiredRegionRule rule = new ValidationProposalRequiredRegionRule("validation proposal needs a value");
        ValidationProposal item = ValidationProposals.newValidationProposal("", "");
        item.setRegion("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}

package com.acme.finance.leasing.renewal.renewalproposal;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class GlobalRenewalProposalCountryLengthRuleTest {
    @Test
    void flagsALongCountry() {
        GlobalRenewalProposalCountryLengthRule rule = new GlobalRenewalProposalCountryLengthRule(32);
        GlobalRenewalProposal item = GlobalRenewalProposals.newGlobalRenewalProposal("x", "y");
        item.setCountry("x".repeat(33));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCountry("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}

package com.acme.finance.leasing.renewal.renewalproposal;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class GlobalRenewalProposalRequiredCountryRuleTest {
    @Test
    void flagsABlankCountry() {
        GlobalRenewalProposalRequiredCountryRule rule = new GlobalRenewalProposalRequiredCountryRule("global renewal proposal needs a value");
        GlobalRenewalProposal item = GlobalRenewalProposals.newGlobalRenewalProposal("", "");
        item.setCountry("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}

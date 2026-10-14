package com.acme.finance.leasing.renewal.renewalproposal;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class GlobalRenewalProposalRequiredNameRuleTest {
    @Test
    void flagsABlankName() {
        GlobalRenewalProposalRequiredNameRule rule = new GlobalRenewalProposalRequiredNameRule("global renewal proposal needs a value");
        GlobalRenewalProposal item = GlobalRenewalProposals.newGlobalRenewalProposal("", "");
        item.setName("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}

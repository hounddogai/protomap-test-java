package com.acme.finance.revrec.billing.template;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class BillingProposalRequiredReviewerRuleTest {
    @Test
    void flagsABlankReviewer() {
        BillingProposalRequiredReviewerRule rule = new BillingProposalRequiredReviewerRule("billing proposal needs this field");
        BillingProposal item = BillingProposals.newBillingProposal("", "");
        item.setReviewer("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}

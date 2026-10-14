package com.acme.finance.revrec.billing.template;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class BillingProposalTitleLengthRuleTest {
    @Test
    void flagsALongTitle() {
        BillingProposalTitleLengthRule rule = new BillingProposalTitleLengthRule(255);
        BillingProposal item = BillingProposals.newBillingProposal("x", "y");
        item.setTitle("x".repeat(256));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setTitle("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}

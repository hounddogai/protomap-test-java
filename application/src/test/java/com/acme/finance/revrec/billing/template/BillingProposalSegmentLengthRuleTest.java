package com.acme.finance.revrec.billing.template;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class BillingProposalSegmentLengthRuleTest {
    @Test
    void flagsALongSegment() {
        BillingProposalSegmentLengthRule rule = new BillingProposalSegmentLengthRule(86400);
        BillingProposal item = BillingProposals.newBillingProposal("x", "y");
        item.setSegment("x".repeat(86401));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setSegment("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}

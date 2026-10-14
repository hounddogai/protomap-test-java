package com.acme.finance.revrec.billing.billingsegment;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PrimaryBillingDraftTitleLengthRuleTest {
    @Test
    void flagsALongTitle() {
        PrimaryBillingDraftTitleLengthRule rule = new PrimaryBillingDraftTitleLengthRule(255);
        PrimaryBillingDraft item = PrimaryBillingDrafts.newPrimaryBillingDraft("x", "y");
        item.setTitle("x".repeat(256));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setTitle("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}

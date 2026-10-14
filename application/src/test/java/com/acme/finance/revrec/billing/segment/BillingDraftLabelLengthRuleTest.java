package com.acme.finance.revrec.billing.segment;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class BillingDraftLabelLengthRuleTest {
    @Test
    void flagsALongLabel() {
        BillingDraftLabelLengthRule rule = new BillingDraftLabelLengthRule(32);
        BillingDraft item = BillingDrafts.newBillingDraft("x", "y");
        item.setLabel("x".repeat(33));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setLabel("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}

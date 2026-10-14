package com.acme.finance.revrec.billing.segment;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class BillingDraftCategoryLengthRuleTest {
    @Test
    void flagsALongCategory() {
        BillingDraftCategoryLengthRule rule = new BillingDraftCategoryLengthRule(120);
        BillingDraft item = BillingDrafts.newBillingDraft("x", "y");
        item.setCategory("x".repeat(121));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCategory("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}

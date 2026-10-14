package com.acme.finance.revrec.billing.segment;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class BillingDraftRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        BillingDraftRequiredCodeRule rule = new BillingDraftRequiredCodeRule("billing draft needs this field");
        BillingDraft item = BillingDrafts.newBillingDraft("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}

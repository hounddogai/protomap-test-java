package com.acme.finance.revrec.billing.billingsegment;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PrimaryBillingDraftRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        PrimaryBillingDraftRequiredCodeRule rule = new PrimaryBillingDraftRequiredCodeRule("primary billing draft needs this field");
        PrimaryBillingDraft item = PrimaryBillingDrafts.newPrimaryBillingDraft("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}

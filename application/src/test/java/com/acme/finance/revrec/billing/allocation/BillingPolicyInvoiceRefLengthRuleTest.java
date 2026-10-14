package com.acme.finance.revrec.billing.allocation;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class BillingPolicyInvoiceRefLengthRuleTest {
    @Test
    void flagsALongInvoiceRef() {
        BillingPolicyInvoiceRefLengthRule rule = new BillingPolicyInvoiceRefLengthRule(32);
        BillingPolicy item = BillingPolicies.newBillingPolicy("x", "y");
        item.setInvoiceRef("x".repeat(33));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setInvoiceRef("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}

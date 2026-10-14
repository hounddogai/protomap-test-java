package com.acme.finance.revrec.billing.quota;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class BillingQuotaTitleLengthRuleTest {
    @Test
    void flagsALongTitle() {
        BillingQuotaTitleLengthRule rule = new BillingQuotaTitleLengthRule(120);
        BillingQuota item = BillingQuotas.newBillingQuota("x", "y");
        item.setTitle("x".repeat(121));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setTitle("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}

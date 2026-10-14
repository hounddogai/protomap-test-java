package com.acme.finance.revrec.billing.quota;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class BillingQuotaRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        BillingQuotaRequiredCodeRule rule = new BillingQuotaRequiredCodeRule("billing quota needs an entry");
        BillingQuota item = BillingQuotas.newBillingQuota("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}

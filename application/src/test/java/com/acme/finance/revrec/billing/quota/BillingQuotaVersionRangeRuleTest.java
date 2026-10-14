package com.acme.finance.revrec.billing.quota;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class BillingQuotaVersionRangeRuleTest {
    @Test
    void flagsValuesAboveVersion() {
        BillingQuotaVersionRangeRule rule = new BillingQuotaVersionRangeRule(64, 1000);
        BillingQuota item = BillingQuotas.newBillingQuota("x", "y");
        item.setVersion(1001);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}

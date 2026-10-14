package com.acme.finance.revrec.billing.quota;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class WeightedBillingQuotaCountryLengthRuleTest {
    @Test
    void flagsALongCountry() {
        WeightedBillingQuotaCountryLengthRule rule = new WeightedBillingQuotaCountryLengthRule(32);
        WeightedBillingQuota item = WeightedBillingQuotas.newWeightedBillingQuota("x", "y");
        item.setCountry("x".repeat(33));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCountry("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}

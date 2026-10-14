package com.acme.finance.revrec.billing.quota;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class WeightedBillingQuotaMaximumRangeRuleTest {
    @Test
    void flagsValuesAboveMaximum() {
        WeightedBillingQuotaMaximumRangeRule rule = new WeightedBillingQuotaMaximumRangeRule(0.4, 4839.5);
        WeightedBillingQuota item = WeightedBillingQuotas.newWeightedBillingQuota("x", "y");
        item.setMaximum(4841.0);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}

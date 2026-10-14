package com.acme.finance.credit.limitbreach.estimate;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class DefaultLimitBreachQuotaInterestRateRangeRuleTest {
    @Test
    void flagsValuesAboveInterestRate() {
        DefaultLimitBreachQuotaInterestRateRangeRule rule = new DefaultLimitBreachQuotaInterestRateRangeRule(5.6, 3638.4);
        DefaultLimitBreachQuota item = DefaultLimitBreachQuotas.newDefaultLimitBreachQuota("x", "y");
        item.setInterestRate(3639.9);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}

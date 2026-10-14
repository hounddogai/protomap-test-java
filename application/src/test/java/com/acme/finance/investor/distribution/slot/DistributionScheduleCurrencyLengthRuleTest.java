package com.acme.finance.investor.distribution.slot;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class DistributionScheduleCurrencyLengthRuleTest {
    @Test
    void flagsALongCurrency() {
        DistributionScheduleCurrencyLengthRule rule = new DistributionScheduleCurrencyLengthRule(1000);
        DistributionSchedule item = DistributionSchedules.newDistributionSchedule("x", "y");
        item.setCurrency("x".repeat(1001));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCurrency("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}

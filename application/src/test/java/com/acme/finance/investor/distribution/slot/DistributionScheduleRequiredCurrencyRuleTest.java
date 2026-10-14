package com.acme.finance.investor.distribution.slot;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class DistributionScheduleRequiredCurrencyRuleTest {
    @Test
    void flagsABlankCurrency() {
        DistributionScheduleRequiredCurrencyRule rule = new DistributionScheduleRequiredCurrencyRule("distribution schedule needs a value");
        DistributionSchedule item = DistributionSchedules.newDistributionSchedule("", "");
        item.setCurrency("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}

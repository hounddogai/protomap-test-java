package com.acme.finance.revrec.schedule.batch;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ScheduleOverrideCurrencyLengthRuleTest {
    @Test
    void flagsALongCurrency() {
        ScheduleOverrideCurrencyLengthRule rule = new ScheduleOverrideCurrencyLengthRule(255);
        ScheduleOverride item = ScheduleOverrides.newScheduleOverride("x", "y");
        item.setCurrency("x".repeat(256));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCurrency("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}

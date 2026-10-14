package com.acme.finance.leasing.renewal.entry;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class RenewalForecastNameLengthRuleTest {
    @Test
    void flagsALongName() {
        RenewalForecastNameLengthRule rule = new RenewalForecastNameLengthRule(86400);
        RenewalForecast item = RenewalForecasts.newRenewalForecast("x", "y");
        item.setName("x".repeat(86401));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setName("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}

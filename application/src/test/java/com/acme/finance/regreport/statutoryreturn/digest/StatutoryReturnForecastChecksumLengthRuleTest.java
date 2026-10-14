package com.acme.finance.regreport.statutoryreturn.digest;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class StatutoryReturnForecastChecksumLengthRuleTest {
    @Test
    void flagsALongChecksum() {
        StatutoryReturnForecastChecksumLengthRule rule = new StatutoryReturnForecastChecksumLengthRule(86400);
        StatutoryReturnForecast item = StatutoryReturnForecasts.newStatutoryReturnForecast("x", "y");
        item.setChecksum("x".repeat(86401));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setChecksum("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}

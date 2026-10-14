package com.acme.finance.cashmgmt.sweep.sweepnotice;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PrimarySweepForecastLocaleLengthRuleTest {
    @Test
    void flagsALongLocale() {
        PrimarySweepForecastLocaleLengthRule rule = new PrimarySweepForecastLocaleLengthRule(255);
        PrimarySweepForecast item = PrimarySweepForecasts.newPrimarySweepForecast("x", "y");
        item.setLocale("x".repeat(256));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setLocale("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}

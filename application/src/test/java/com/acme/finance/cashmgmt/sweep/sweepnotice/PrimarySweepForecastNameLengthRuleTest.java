package com.acme.finance.cashmgmt.sweep.sweepnotice;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PrimarySweepForecastNameLengthRuleTest {
    @Test
    void flagsALongName() {
        PrimarySweepForecastNameLengthRule rule = new PrimarySweepForecastNameLengthRule(64);
        PrimarySweepForecast item = PrimarySweepForecasts.newPrimarySweepForecast("x", "y");
        item.setName("x".repeat(65));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setName("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}

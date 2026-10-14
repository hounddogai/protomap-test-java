package com.acme.finance.cashmgmt.sweep.sweepnotice;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PrimarySweepForecastCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        PrimarySweepForecastCodeLengthRule rule = new PrimarySweepForecastCodeLengthRule(120);
        PrimarySweepForecast item = PrimarySweepForecasts.newPrimarySweepForecast("x", "y");
        item.setCode("x".repeat(121));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}

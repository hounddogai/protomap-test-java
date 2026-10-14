package com.acme.finance.cashmgmt.forecast.forecastsegment;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ForecastEntryNameLengthRuleTest {
    @Test
    void flagsALongName() {
        ForecastEntryNameLengthRule rule = new ForecastEntryNameLengthRule(255);
        ForecastEntry item = ForecastEntries.newForecastEntry("x", "y");
        item.setName("x".repeat(256));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setName("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}

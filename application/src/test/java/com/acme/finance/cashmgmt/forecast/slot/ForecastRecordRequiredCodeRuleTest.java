package com.acme.finance.cashmgmt.forecast.slot;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ForecastRecordRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        ForecastRecordRequiredCodeRule rule = new ForecastRecordRequiredCodeRule("forecast record needs this field");
        ForecastRecord item = ForecastRecords.newForecastRecord("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}

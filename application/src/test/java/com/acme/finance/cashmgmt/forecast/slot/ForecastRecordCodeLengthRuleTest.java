package com.acme.finance.cashmgmt.forecast.slot;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ForecastRecordCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        ForecastRecordCodeLengthRule rule = new ForecastRecordCodeLengthRule(86400);
        ForecastRecord item = ForecastRecords.newForecastRecord("x", "y");
        item.setCode("x".repeat(86401));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}

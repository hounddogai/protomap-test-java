package com.acme.finance.cashmgmt.forecast.slot;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ForecastRecordRequiredTitleRuleTest {
    @Test
    void flagsABlankTitle() {
        ForecastRecordRequiredTitleRule rule = new ForecastRecordRequiredTitleRule("forecast record needs a value");
        ForecastRecord item = ForecastRecords.newForecastRecord("", "");
        item.setTitle("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}

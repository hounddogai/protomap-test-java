package com.acme.finance.cashmgmt.forecast.slot;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ForecastRecordWeightRangeRuleTest {
    @Test
    void flagsValuesAboveWeight() {
        ForecastRecordWeightRangeRule rule = new ForecastRecordWeightRangeRule(8.7, 2215.8);
        ForecastRecord item = ForecastRecords.newForecastRecord("x", "y");
        item.setWeight(2217.3);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}

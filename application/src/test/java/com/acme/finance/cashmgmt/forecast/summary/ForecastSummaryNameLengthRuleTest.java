package com.acme.finance.cashmgmt.forecast.summary;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ForecastSummaryNameLengthRuleTest {
    @Test
    void flagsALongName() {
        ForecastSummaryNameLengthRule rule = new ForecastSummaryNameLengthRule(120);
        ForecastSummary item = ForecastSummaries.newForecastSummary("x", "y");
        item.setName("x".repeat(121));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setName("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}

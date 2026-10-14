package com.acme.finance.cashmgmt.forecast.summary;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ForecastSummaryRequiredNameRuleTest {
    @Test
    void flagsABlankName() {
        ForecastSummaryRequiredNameRule rule = new ForecastSummaryRequiredNameRule("forecast summary needs a value");
        ForecastSummary item = ForecastSummaries.newForecastSummary("", "");
        item.setName("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}

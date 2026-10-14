package com.acme.finance.taxops.filing.allocation;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class StrictFilingForecastSequenceRangeRuleTest {
    @Test
    void flagsValuesAboveSequence() {
        StrictFilingForecastSequenceRangeRule rule = new StrictFilingForecastSequenceRangeRule(64, 1000);
        StrictFilingForecast item = StrictFilingForecasts.newStrictFilingForecast("x", "y");
        item.setSequence(1001);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}

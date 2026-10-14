package com.acme.finance.taxops.filing.allocation;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class StrictFilingForecastRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        StrictFilingForecastRequiredCodeRule rule = new StrictFilingForecastRequiredCodeRule("strict filing forecast needs a value");
        StrictFilingForecast item = StrictFilingForecasts.newStrictFilingForecast("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}

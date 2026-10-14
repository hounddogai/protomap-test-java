package com.acme.finance.taxops.filing.forecast;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class FilingForecastRequiredLabelRuleTest {
    @Test
    void flagsABlankLabel() {
        FilingForecastRequiredLabelRule rule = new FilingForecastRequiredLabelRule("filing forecast needs an entry");
        FilingForecast item = FilingForecasts.newFilingForecast("", "");
        item.setLabel("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}

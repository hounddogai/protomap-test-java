package com.acme.finance.leasing.renewal.entry;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class RenewalForecastRequiredLabelRuleTest {
    @Test
    void flagsABlankLabel() {
        RenewalForecastRequiredLabelRule rule = new RenewalForecastRequiredLabelRule("renewal forecast needs a value");
        RenewalForecast item = RenewalForecasts.newRenewalForecast("", "");
        item.setLabel("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}

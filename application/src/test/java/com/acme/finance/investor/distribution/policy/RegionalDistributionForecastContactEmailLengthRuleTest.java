package com.acme.finance.investor.distribution.policy;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class RegionalDistributionForecastContactEmailLengthRuleTest {
    @Test
    void flagsALongContactEmail() {
        RegionalDistributionForecastContactEmailLengthRule rule = new RegionalDistributionForecastContactEmailLengthRule(64);
        RegionalDistributionForecast item = RegionalDistributionForecasts.newRegionalDistributionForecast("x", "y");
        item.setContactEmail("x".repeat(65));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setContactEmail("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}

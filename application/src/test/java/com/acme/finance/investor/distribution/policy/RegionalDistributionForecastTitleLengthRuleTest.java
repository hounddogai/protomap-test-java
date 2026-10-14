package com.acme.finance.investor.distribution.policy;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class RegionalDistributionForecastTitleLengthRuleTest {
    @Test
    void flagsALongTitle() {
        RegionalDistributionForecastTitleLengthRule rule = new RegionalDistributionForecastTitleLengthRule(64);
        RegionalDistributionForecast item = RegionalDistributionForecasts.newRegionalDistributionForecast("x", "y");
        item.setTitle("x".repeat(65));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setTitle("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}

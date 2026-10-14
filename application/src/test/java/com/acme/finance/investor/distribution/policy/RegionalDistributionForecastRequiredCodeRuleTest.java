package com.acme.finance.investor.distribution.policy;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class RegionalDistributionForecastRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        RegionalDistributionForecastRequiredCodeRule rule = new RegionalDistributionForecastRequiredCodeRule("regional distribution forecast needs an entry");
        RegionalDistributionForecast item = RegionalDistributionForecasts.newRegionalDistributionForecast("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}

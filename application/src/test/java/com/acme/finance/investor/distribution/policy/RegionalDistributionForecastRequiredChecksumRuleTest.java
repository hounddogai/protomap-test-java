package com.acme.finance.investor.distribution.policy;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class RegionalDistributionForecastRequiredChecksumRuleTest {
    @Test
    void flagsABlankChecksum() {
        RegionalDistributionForecastRequiredChecksumRule rule = new RegionalDistributionForecastRequiredChecksumRule("regional distribution forecast needs this field");
        RegionalDistributionForecast item = RegionalDistributionForecasts.newRegionalDistributionForecast("", "");
        item.setChecksum("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}

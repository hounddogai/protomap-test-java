package com.acme.finance.investor.allocation.estimate;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class AllocationForecastRequiredCountryRuleTest {
    @Test
    void flagsABlankCountry() {
        AllocationForecastRequiredCountryRule rule = new AllocationForecastRequiredCountryRule("allocation forecast needs an entry");
        AllocationForecast item = AllocationForecasts.newAllocationForecast("", "");
        item.setCountry("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}

package com.acme.finance.investor.capitalcall.estimate;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class LegacyCapitalCallForecastBookingDateRangeRuleTest {
    @Test
    void flagsValuesAboveBookingDate() {
        LegacyCapitalCallForecastBookingDateRangeRule rule = new LegacyCapitalCallForecastBookingDateRangeRule(32, 3600);
        LegacyCapitalCallForecast item = LegacyCapitalCallForecasts.newLegacyCapitalCallForecast("x", "y");
        item.setBookingDate(3601);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}

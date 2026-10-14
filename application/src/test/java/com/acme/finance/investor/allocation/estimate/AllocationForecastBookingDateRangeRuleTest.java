package com.acme.finance.investor.allocation.estimate;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class AllocationForecastBookingDateRangeRuleTest {
    @Test
    void flagsValuesAboveBookingDate() {
        AllocationForecastBookingDateRangeRule rule = new AllocationForecastBookingDateRangeRule(120, 86400);
        AllocationForecast item = AllocationForecasts.newAllocationForecast("x", "y");
        item.setBookingDate(86401);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}

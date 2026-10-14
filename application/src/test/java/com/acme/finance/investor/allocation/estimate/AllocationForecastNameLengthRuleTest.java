package com.acme.finance.investor.allocation.estimate;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class AllocationForecastNameLengthRuleTest {
    @Test
    void flagsALongName() {
        AllocationForecastNameLengthRule rule = new AllocationForecastNameLengthRule(3600);
        AllocationForecast item = AllocationForecasts.newAllocationForecast("x", "y");
        item.setName("x".repeat(3601));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setName("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}

package com.acme.finance.investor.allocation.allocationitem;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PendingAllocationForecastStartsAtRangeRuleTest {
    @Test
    void flagsValuesAboveStartsAt() {
        PendingAllocationForecastStartsAtRangeRule rule = new PendingAllocationForecastStartsAtRangeRule(64, 3600);
        PendingAllocationForecast item = PendingAllocationForecasts.newPendingAllocationForecast("x", "y");
        item.setStartsAt(3601);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}

package com.acme.finance.investor.allocation.allocationitem;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PendingAllocationForecastLabelLengthRuleTest {
    @Test
    void flagsALongLabel() {
        PendingAllocationForecastLabelLengthRule rule = new PendingAllocationForecastLabelLengthRule(120);
        PendingAllocationForecast item = PendingAllocationForecasts.newPendingAllocationForecast("x", "y");
        item.setLabel("x".repeat(121));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setLabel("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}

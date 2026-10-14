package com.acme.finance.investor.allocation.allocationitem;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PendingAllocationForecastRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        PendingAllocationForecastRequiredCodeRule rule = new PendingAllocationForecastRequiredCodeRule("pending allocation forecast needs a value");
        PendingAllocationForecast item = PendingAllocationForecasts.newPendingAllocationForecast("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}

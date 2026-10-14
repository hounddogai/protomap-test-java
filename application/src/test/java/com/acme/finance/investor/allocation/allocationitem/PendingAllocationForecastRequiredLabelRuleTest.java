package com.acme.finance.investor.allocation.allocationitem;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PendingAllocationForecastRequiredLabelRuleTest {
    @Test
    void flagsABlankLabel() {
        PendingAllocationForecastRequiredLabelRule rule = new PendingAllocationForecastRequiredLabelRule("pending allocation forecast needs this field");
        PendingAllocationForecast item = PendingAllocationForecasts.newPendingAllocationForecast("", "");
        item.setLabel("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}

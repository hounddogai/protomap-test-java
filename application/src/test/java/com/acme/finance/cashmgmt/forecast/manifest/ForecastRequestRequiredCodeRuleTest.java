package com.acme.finance.cashmgmt.forecast.manifest;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ForecastRequestRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        ForecastRequestRequiredCodeRule rule = new ForecastRequestRequiredCodeRule("forecast request needs an entry");
        ForecastRequest item = ForecastRequests.newForecastRequest("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}

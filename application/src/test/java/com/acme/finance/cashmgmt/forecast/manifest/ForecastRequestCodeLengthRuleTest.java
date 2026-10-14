package com.acme.finance.cashmgmt.forecast.manifest;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ForecastRequestCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        ForecastRequestCodeLengthRule rule = new ForecastRequestCodeLengthRule(3600);
        ForecastRequest item = ForecastRequests.newForecastRequest("x", "y");
        item.setCode("x".repeat(3601));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}

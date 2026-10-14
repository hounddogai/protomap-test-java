package com.acme.finance.cashmgmt.forecast.manifest;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ForecastRequestNameLengthRuleTest {
    @Test
    void flagsALongName() {
        ForecastRequestNameLengthRule rule = new ForecastRequestNameLengthRule(120);
        ForecastRequest item = ForecastRequests.newForecastRequest("x", "y");
        item.setName("x".repeat(121));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setName("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}

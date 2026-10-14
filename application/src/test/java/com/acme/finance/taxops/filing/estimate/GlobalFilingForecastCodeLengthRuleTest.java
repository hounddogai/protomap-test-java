package com.acme.finance.taxops.filing.estimate;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class GlobalFilingForecastCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        GlobalFilingForecastCodeLengthRule rule = new GlobalFilingForecastCodeLengthRule(80);
        GlobalFilingForecast item = GlobalFilingForecasts.newGlobalFilingForecast("x", "y");
        item.setCode("x".repeat(81));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}

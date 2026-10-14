package com.acme.finance.taxops.filing.estimate;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class GlobalFilingForecastChecksumLengthRuleTest {
    @Test
    void flagsALongChecksum() {
        GlobalFilingForecastChecksumLengthRule rule = new GlobalFilingForecastChecksumLengthRule(1000);
        GlobalFilingForecast item = GlobalFilingForecasts.newGlobalFilingForecast("x", "y");
        item.setChecksum("x".repeat(1001));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setChecksum("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}

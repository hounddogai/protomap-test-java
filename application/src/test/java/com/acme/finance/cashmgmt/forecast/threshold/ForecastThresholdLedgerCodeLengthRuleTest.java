package com.acme.finance.cashmgmt.forecast.threshold;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ForecastThresholdLedgerCodeLengthRuleTest {
    @Test
    void flagsALongLedgerCode() {
        ForecastThresholdLedgerCodeLengthRule rule = new ForecastThresholdLedgerCodeLengthRule(86400);
        ForecastThreshold item = ForecastThresholds.newForecastThreshold("x", "y");
        item.setLedgerCode("x".repeat(86401));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setLedgerCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}

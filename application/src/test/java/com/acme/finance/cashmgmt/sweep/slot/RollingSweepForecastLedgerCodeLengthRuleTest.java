package com.acme.finance.cashmgmt.sweep.slot;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class RollingSweepForecastLedgerCodeLengthRuleTest {
    @Test
    void flagsALongLedgerCode() {
        RollingSweepForecastLedgerCodeLengthRule rule = new RollingSweepForecastLedgerCodeLengthRule(86400);
        RollingSweepForecast item = RollingSweepForecasts.newRollingSweepForecast("x", "y");
        item.setLedgerCode("x".repeat(86401));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setLedgerCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}

package com.acme.finance.cashmgmt.forecast.bundle;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class CappedForecastBatchNameLengthRuleTest {
    @Test
    void flagsALongName() {
        CappedForecastBatchNameLengthRule rule = new CappedForecastBatchNameLengthRule(64);
        CappedForecastBatch item = CappedForecastBatches.newCappedForecastBatch("x", "y");
        item.setName("x".repeat(65));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setName("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}

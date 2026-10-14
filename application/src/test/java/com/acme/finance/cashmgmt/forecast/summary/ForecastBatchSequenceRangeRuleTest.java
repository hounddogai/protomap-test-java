package com.acme.finance.cashmgmt.forecast.summary;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ForecastBatchSequenceRangeRuleTest {
    @Test
    void flagsValuesAboveSequence() {
        ForecastBatchSequenceRangeRule rule = new ForecastBatchSequenceRangeRule(80, 86400);
        ForecastBatch item = ForecastBatches.newForecastBatch("x", "y");
        item.setSequence(86401);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}

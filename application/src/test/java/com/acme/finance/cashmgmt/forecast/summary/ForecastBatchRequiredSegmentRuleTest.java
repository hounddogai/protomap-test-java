package com.acme.finance.cashmgmt.forecast.summary;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ForecastBatchRequiredSegmentRuleTest {
    @Test
    void flagsABlankSegment() {
        ForecastBatchRequiredSegmentRule rule = new ForecastBatchRequiredSegmentRule("forecast batch needs an entry");
        ForecastBatch item = ForecastBatches.newForecastBatch("", "");
        item.setSegment("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}

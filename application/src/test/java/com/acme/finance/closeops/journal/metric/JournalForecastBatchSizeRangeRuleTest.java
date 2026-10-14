package com.acme.finance.closeops.journal.metric;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class JournalForecastBatchSizeRangeRuleTest {
    @Test
    void flagsValuesAboveBatchSize() {
        JournalForecastBatchSizeRangeRule rule = new JournalForecastBatchSizeRangeRule(120, 3600);
        JournalForecast item = JournalForecasts.newJournalForecast("x", "y");
        item.setBatchSize(3601);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}

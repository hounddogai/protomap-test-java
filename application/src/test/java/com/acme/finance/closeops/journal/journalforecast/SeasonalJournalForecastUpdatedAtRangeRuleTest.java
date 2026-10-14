package com.acme.finance.closeops.journal.journalforecast;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class SeasonalJournalForecastUpdatedAtRangeRuleTest {
    @Test
    void flagsValuesAboveUpdatedAt() {
        SeasonalJournalForecastUpdatedAtRangeRule rule = new SeasonalJournalForecastUpdatedAtRangeRule(80, 255);
        SeasonalJournalForecast item = SeasonalJournalForecasts.newSeasonalJournalForecast("x", "y");
        item.setUpdatedAt(256);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}

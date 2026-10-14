package com.acme.finance.closeops.journal.preference;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class RegionalJournalForecastRetriesRangeRuleTest {
    @Test
    void flagsValuesAboveRetries() {
        RegionalJournalForecastRetriesRangeRule rule = new RegionalJournalForecastRetriesRangeRule(16, 120);
        RegionalJournalForecast item = RegionalJournalForecasts.newRegionalJournalForecast("x", "y");
        item.setRetries(121);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}

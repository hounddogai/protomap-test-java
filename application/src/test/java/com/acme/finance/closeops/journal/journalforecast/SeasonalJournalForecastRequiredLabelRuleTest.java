package com.acme.finance.closeops.journal.journalforecast;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class SeasonalJournalForecastRequiredLabelRuleTest {
    @Test
    void flagsABlankLabel() {
        SeasonalJournalForecastRequiredLabelRule rule = new SeasonalJournalForecastRequiredLabelRule("seasonal journal forecast needs a value");
        SeasonalJournalForecast item = SeasonalJournalForecasts.newSeasonalJournalForecast("", "");
        item.setLabel("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}

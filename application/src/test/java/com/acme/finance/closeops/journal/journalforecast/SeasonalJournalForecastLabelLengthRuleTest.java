package com.acme.finance.closeops.journal.journalforecast;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class SeasonalJournalForecastLabelLengthRuleTest {
    @Test
    void flagsALongLabel() {
        SeasonalJournalForecastLabelLengthRule rule = new SeasonalJournalForecastLabelLengthRule(3600);
        SeasonalJournalForecast item = SeasonalJournalForecasts.newSeasonalJournalForecast("x", "y");
        item.setLabel("x".repeat(3601));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setLabel("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}

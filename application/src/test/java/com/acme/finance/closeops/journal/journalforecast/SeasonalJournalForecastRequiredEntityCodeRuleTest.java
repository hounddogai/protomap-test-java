package com.acme.finance.closeops.journal.journalforecast;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class SeasonalJournalForecastRequiredEntityCodeRuleTest {
    @Test
    void flagsABlankEntityCode() {
        SeasonalJournalForecastRequiredEntityCodeRule rule = new SeasonalJournalForecastRequiredEntityCodeRule("seasonal journal forecast needs an entry");
        SeasonalJournalForecast item = SeasonalJournalForecasts.newSeasonalJournalForecast("", "");
        item.setEntityCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}

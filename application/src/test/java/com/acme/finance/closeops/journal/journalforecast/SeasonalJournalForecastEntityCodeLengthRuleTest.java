package com.acme.finance.closeops.journal.journalforecast;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class SeasonalJournalForecastEntityCodeLengthRuleTest {
    @Test
    void flagsALongEntityCode() {
        SeasonalJournalForecastEntityCodeLengthRule rule = new SeasonalJournalForecastEntityCodeLengthRule(64);
        SeasonalJournalForecast item = SeasonalJournalForecasts.newSeasonalJournalForecast("x", "y");
        item.setEntityCode("x".repeat(65));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setEntityCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}

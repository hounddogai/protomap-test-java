package com.acme.finance.closeops.journal.preference;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class RegionalJournalForecastSourceLengthRuleTest {
    @Test
    void flagsALongSource() {
        RegionalJournalForecastSourceLengthRule rule = new RegionalJournalForecastSourceLengthRule(120);
        RegionalJournalForecast item = RegionalJournalForecasts.newRegionalJournalForecast("x", "y");
        item.setSource("x".repeat(121));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setSource("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}

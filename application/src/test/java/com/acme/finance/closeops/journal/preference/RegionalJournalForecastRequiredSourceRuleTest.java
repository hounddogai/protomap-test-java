package com.acme.finance.closeops.journal.preference;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class RegionalJournalForecastRequiredSourceRuleTest {
    @Test
    void flagsABlankSource() {
        RegionalJournalForecastRequiredSourceRule rule = new RegionalJournalForecastRequiredSourceRule("regional journal forecast needs a value");
        RegionalJournalForecast item = RegionalJournalForecasts.newRegionalJournalForecast("", "");
        item.setSource("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}

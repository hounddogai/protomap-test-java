package com.acme.finance.closeops.journal.preference;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class RegionalJournalForecastRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        RegionalJournalForecastRequiredCodeRule rule = new RegionalJournalForecastRequiredCodeRule("regional journal forecast needs a value");
        RegionalJournalForecast item = RegionalJournalForecasts.newRegionalJournalForecast("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}

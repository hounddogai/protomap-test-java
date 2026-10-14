package com.acme.finance.closeops.journal.preference;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class RegionalJournalForecastCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        RegionalJournalForecastCodeLengthRule rule = new RegionalJournalForecastCodeLengthRule(64);
        RegionalJournalForecast item = RegionalJournalForecasts.newRegionalJournalForecast("x", "y");
        item.setCode("x".repeat(65));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}

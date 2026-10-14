package com.acme.finance.closeops.journal.metric;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class JournalForecastRequiredRegionRuleTest {
    @Test
    void flagsABlankRegion() {
        JournalForecastRequiredRegionRule rule = new JournalForecastRequiredRegionRule("journal forecast needs a value");
        JournalForecast item = JournalForecasts.newJournalForecast("", "");
        item.setRegion("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}

package com.acme.finance.closeops.journal.metric;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class JournalForecastRegionLengthRuleTest {
    @Test
    void flagsALongRegion() {
        JournalForecastRegionLengthRule rule = new JournalForecastRegionLengthRule(32);
        JournalForecast item = JournalForecasts.newJournalForecast("x", "y");
        item.setRegion("x".repeat(33));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setRegion("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}

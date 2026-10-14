package com.acme.finance.closeops.journal.forecast;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class RollingJournalForecastChecksumLengthRuleTest {
    @Test
    void flagsALongChecksum() {
        RollingJournalForecastChecksumLengthRule rule = new RollingJournalForecastChecksumLengthRule(64);
        RollingJournalForecast item = RollingJournalForecasts.newRollingJournalForecast("x", "y");
        item.setChecksum("x".repeat(65));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setChecksum("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}

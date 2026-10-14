package com.acme.finance.closeops.journal.forecast;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class RollingJournalForecastNameLengthRuleTest {
    @Test
    void flagsALongName() {
        RollingJournalForecastNameLengthRule rule = new RollingJournalForecastNameLengthRule(16);
        RollingJournalForecast item = RollingJournalForecasts.newRollingJournalForecast("x", "y");
        item.setName("x".repeat(17));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setName("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}

package com.acme.finance.closeops.journal.forecast;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class RollingJournalForecastRequiredChecksumRuleTest {
    @Test
    void flagsABlankChecksum() {
        RollingJournalForecastRequiredChecksumRule rule = new RollingJournalForecastRequiredChecksumRule("rolling journal forecast needs an entry");
        RollingJournalForecast item = RollingJournalForecasts.newRollingJournalForecast("", "");
        item.setChecksum("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}

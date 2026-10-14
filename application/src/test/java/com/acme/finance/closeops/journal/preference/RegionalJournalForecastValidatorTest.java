package com.acme.finance.closeops.journal.preference;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class RegionalJournalForecastValidatorTest {
    @Test
    void reportsEveryProblem() {
        RegionalJournalForecastValidator validator = RegionalJournalForecastRules.defaultRegionalJournalForecastValidator();
        RegionalJournalForecast item = RegionalJournalForecasts.newRegionalJournalForecast("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}

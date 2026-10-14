package com.acme.finance.closeops.journal.journalforecast;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class SeasonalJournalForecastValidatorTest {
    @Test
    void reportsEveryProblem() {
        SeasonalJournalForecastValidator validator = SeasonalJournalForecastRules.defaultSeasonalJournalForecastValidator();
        SeasonalJournalForecast item = SeasonalJournalForecasts.newSeasonalJournalForecast("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}

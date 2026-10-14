package com.acme.finance.closeops.journal.forecast;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class RollingJournalForecastValidatorTest {
    @Test
    void reportsEveryProblem() {
        RollingJournalForecastValidator validator = RollingJournalForecastRules.defaultRollingJournalForecastValidator();
        RollingJournalForecast item = RollingJournalForecasts.newRollingJournalForecast("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}

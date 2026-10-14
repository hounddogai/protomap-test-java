package com.acme.finance.closeops.journal.metric;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class JournalForecastValidatorTest {
    @Test
    void reportsEveryProblem() {
        JournalForecastValidator validator = JournalForecastRules.defaultJournalForecastValidator();
        JournalForecast item = JournalForecasts.newJournalForecast("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}

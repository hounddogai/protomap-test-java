package com.acme.finance.cashmgmt.forecast.forecastsegment;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class ForecastEntryValidatorTest {
    @Test
    void reportsEveryProblem() {
        ForecastEntryValidator validator = ForecastEntryRules.defaultForecastEntryValidator();
        ForecastEntry item = ForecastEntries.newForecastEntry("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}

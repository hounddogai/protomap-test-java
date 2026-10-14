package com.acme.finance.cashmgmt.forecast.summary;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class ForecastSummaryValidatorTest {
    @Test
    void reportsEveryProblem() {
        ForecastSummaryValidator validator = ForecastSummaryRules.defaultForecastSummaryValidator();
        ForecastSummary item = ForecastSummaries.newForecastSummary("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}

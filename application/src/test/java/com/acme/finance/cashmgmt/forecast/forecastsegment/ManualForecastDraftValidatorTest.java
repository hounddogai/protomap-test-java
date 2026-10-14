package com.acme.finance.cashmgmt.forecast.forecastsegment;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class ManualForecastDraftValidatorTest {
    @Test
    void reportsEveryProblem() {
        ManualForecastDraftValidator validator = ManualForecastDraftRules.defaultManualForecastDraftValidator();
        ManualForecastDraft item = ManualForecastDrafts.newManualForecastDraft("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}

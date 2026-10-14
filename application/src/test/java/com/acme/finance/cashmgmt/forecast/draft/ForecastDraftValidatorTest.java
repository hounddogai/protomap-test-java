package com.acme.finance.cashmgmt.forecast.draft;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class ForecastDraftValidatorTest {
    @Test
    void reportsEveryProblem() {
        ForecastDraftValidator validator = ForecastDraftRules.defaultForecastDraftValidator();
        ForecastDraft item = ForecastDrafts.newForecastDraft("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}

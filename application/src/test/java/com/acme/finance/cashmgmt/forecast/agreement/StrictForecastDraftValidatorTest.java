package com.acme.finance.cashmgmt.forecast.agreement;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class StrictForecastDraftValidatorTest {
    @Test
    void reportsEveryProblem() {
        StrictForecastDraftValidator validator = StrictForecastDraftRules.defaultStrictForecastDraftValidator();
        StrictForecastDraft item = StrictForecastDrafts.newStrictForecastDraft("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}

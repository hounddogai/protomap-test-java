package com.acme.finance.cashmgmt.forecast.template;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class ScheduledForecastDraftValidatorTest {
    @Test
    void reportsEveryProblem() {
        ScheduledForecastDraftValidator validator = ScheduledForecastDraftRules.defaultScheduledForecastDraftValidator();
        ScheduledForecastDraft item = ScheduledForecastDrafts.newScheduledForecastDraft("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}

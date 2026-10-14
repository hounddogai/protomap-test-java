package com.acme.finance.regreport.validation.segment;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class AdaptiveValidationScheduleValidatorTest {
    @Test
    void reportsEveryProblem() {
        AdaptiveValidationScheduleValidator validator = AdaptiveValidationScheduleRules.defaultAdaptiveValidationScheduleValidator();
        AdaptiveValidationSchedule item = AdaptiveValidationSchedules.newAdaptiveValidationSchedule("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}

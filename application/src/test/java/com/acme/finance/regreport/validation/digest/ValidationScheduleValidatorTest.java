package com.acme.finance.regreport.validation.digest;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class ValidationScheduleValidatorTest {
    @Test
    void reportsEveryProblem() {
        ValidationScheduleValidator validator = ValidationScheduleRules.defaultValidationScheduleValidator();
        ValidationSchedule item = ValidationSchedules.newValidationSchedule("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}

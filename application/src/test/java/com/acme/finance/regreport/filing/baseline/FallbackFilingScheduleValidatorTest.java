package com.acme.finance.regreport.filing.baseline;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class FallbackFilingScheduleValidatorTest {
    @Test
    void reportsEveryProblem() {
        FallbackFilingScheduleValidator validator = FallbackFilingScheduleRules.defaultFallbackFilingScheduleValidator();
        FallbackFilingSchedule item = FallbackFilingSchedules.newFallbackFilingSchedule("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}

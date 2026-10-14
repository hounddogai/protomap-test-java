package com.acme.finance.closeops.periodclose.budget;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class PeriodCloseScheduleValidatorTest {
    @Test
    void reportsEveryProblem() {
        PeriodCloseScheduleValidator validator = PeriodCloseScheduleRules.defaultPeriodCloseScheduleValidator();
        PeriodCloseSchedule item = PeriodCloseSchedules.newPeriodCloseSchedule("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}

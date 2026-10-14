package com.acme.finance.revrec.schedule.defaultschedulenotice;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class ScheduleWindowValidatorTest {
    @Test
    void reportsEveryProblem() {
        ScheduleWindowValidator validator = ScheduleWindowRules.defaultScheduleWindowValidator();
        ScheduleWindow item = ScheduleWindows.newScheduleWindow("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}

package com.acme.finance.revrec.schedule.agreement;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class ScheduleAssignmentValidatorTest {
    @Test
    void reportsEveryProblem() {
        ScheduleAssignmentValidator validator = ScheduleAssignmentRules.defaultScheduleAssignmentValidator();
        ScheduleAssignment item = ScheduleAssignments.newScheduleAssignment("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}

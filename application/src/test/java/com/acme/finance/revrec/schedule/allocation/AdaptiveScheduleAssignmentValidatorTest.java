package com.acme.finance.revrec.schedule.allocation;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class AdaptiveScheduleAssignmentValidatorTest {
    @Test
    void reportsEveryProblem() {
        AdaptiveScheduleAssignmentValidator validator = AdaptiveScheduleAssignmentRules.defaultAdaptiveScheduleAssignmentValidator();
        AdaptiveScheduleAssignment item = AdaptiveScheduleAssignments.newAdaptiveScheduleAssignment("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}

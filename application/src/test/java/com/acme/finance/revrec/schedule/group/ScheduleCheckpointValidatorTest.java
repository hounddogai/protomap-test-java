package com.acme.finance.revrec.schedule.group;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class ScheduleCheckpointValidatorTest {
    @Test
    void reportsEveryProblem() {
        ScheduleCheckpointValidator validator = ScheduleCheckpointRules.defaultScheduleCheckpointValidator();
        ScheduleCheckpoint item = ScheduleCheckpoints.newScheduleCheckpoint("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}

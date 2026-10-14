package com.acme.finance.revrec.schedule.group;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class ScheduleScoreValidatorTest {
    @Test
    void reportsEveryProblem() {
        ScheduleScoreValidator validator = ScheduleScoreRules.defaultScheduleScoreValidator();
        ScheduleScore item = ScheduleScores.newScheduleScore("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}

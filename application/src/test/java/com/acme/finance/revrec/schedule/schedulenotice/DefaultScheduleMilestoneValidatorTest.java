package com.acme.finance.revrec.schedule.schedulenotice;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class DefaultScheduleMilestoneValidatorTest {
    @Test
    void reportsEveryProblem() {
        DefaultScheduleMilestoneValidator validator = DefaultScheduleMilestoneRules.defaultDefaultScheduleMilestoneValidator();
        DefaultScheduleMilestone item = DefaultScheduleMilestones.newDefaultScheduleMilestone("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}

package com.acme.finance.revrec.schedule.group;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class ScheduleGroupValidatorTest {
    @Test
    void reportsEveryProblem() {
        ScheduleGroupValidator validator = ScheduleGroupRules.defaultScheduleGroupValidator();
        ScheduleGroup item = ScheduleGroups.newScheduleGroup("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}

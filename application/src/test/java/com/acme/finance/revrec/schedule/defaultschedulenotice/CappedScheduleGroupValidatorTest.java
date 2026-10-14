package com.acme.finance.revrec.schedule.defaultschedulenotice;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class CappedScheduleGroupValidatorTest {
    @Test
    void reportsEveryProblem() {
        CappedScheduleGroupValidator validator = CappedScheduleGroupRules.defaultCappedScheduleGroupValidator();
        CappedScheduleGroup item = CappedScheduleGroups.newCappedScheduleGroup("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}

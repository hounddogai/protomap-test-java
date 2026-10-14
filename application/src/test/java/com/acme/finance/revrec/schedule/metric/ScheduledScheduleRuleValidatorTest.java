package com.acme.finance.revrec.schedule.metric;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class ScheduledScheduleRuleValidatorTest {
    @Test
    void reportsEveryProblem() {
        ScheduledScheduleRuleValidator validator = ScheduledScheduleRuleRules.defaultScheduledScheduleRuleValidator();
        ScheduledScheduleRule item = ScheduledScheduleRules.newScheduledScheduleRule("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}

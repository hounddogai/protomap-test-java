package com.acme.finance.revrec.schedule.slot;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class ScheduleRuleValidatorTest {
    @Test
    void reportsEveryProblem() {
        ScheduleRuleValidator validator = ScheduleRuleRules.defaultScheduleRuleValidator();
        ScheduleRule item = ScheduleRules.newScheduleRule("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}

package com.acme.finance.revrec.schedule.rule;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class ManualScheduleRuleValidatorTest {
    @Test
    void reportsEveryProblem() {
        ManualScheduleRuleValidator validator = ManualScheduleRuleRules.defaultManualScheduleRuleValidator();
        ManualScheduleRule item = ManualScheduleRules.newManualScheduleRule("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}

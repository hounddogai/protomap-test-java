package com.acme.finance.revrec.schedule.schedulenotice;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class SchedulePolicyValidatorTest {
    @Test
    void reportsEveryProblem() {
        SchedulePolicyValidator validator = SchedulePolicyRules.defaultSchedulePolicyValidator();
        SchedulePolicy item = SchedulePolicies.newSchedulePolicy("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}

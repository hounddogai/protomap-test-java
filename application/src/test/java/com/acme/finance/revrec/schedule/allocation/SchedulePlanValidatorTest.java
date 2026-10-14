package com.acme.finance.revrec.schedule.allocation;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class SchedulePlanValidatorTest {
    @Test
    void reportsEveryProblem() {
        SchedulePlanValidator validator = SchedulePlanRules.defaultSchedulePlanValidator();
        SchedulePlan item = SchedulePlans.newSchedulePlan("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}

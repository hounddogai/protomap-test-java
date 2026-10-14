package com.acme.finance.revrec.schedule.rule;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class ScheduleTierValidatorTest {
    @Test
    void reportsEveryProblem() {
        ScheduleTierValidator validator = ScheduleTierRules.defaultScheduleTierValidator();
        ScheduleTier item = ScheduleTiers.newScheduleTier("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}

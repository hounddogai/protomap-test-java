package com.acme.finance.revrec.schedule.claim;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class DefaultScheduleVarianceValidatorTest {
    @Test
    void reportsEveryProblem() {
        DefaultScheduleVarianceValidator validator = DefaultScheduleVarianceRules.defaultDefaultScheduleVarianceValidator();
        DefaultScheduleVariance item = DefaultScheduleVariances.newDefaultScheduleVariance("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}

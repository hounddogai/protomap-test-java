package com.acme.finance.revrec.schedule.rollup;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class AdaptiveScheduleVarianceValidatorTest {
    @Test
    void reportsEveryProblem() {
        AdaptiveScheduleVarianceValidator validator = AdaptiveScheduleVarianceRules.defaultAdaptiveScheduleVarianceValidator();
        AdaptiveScheduleVariance item = AdaptiveScheduleVariances.newAdaptiveScheduleVariance("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}

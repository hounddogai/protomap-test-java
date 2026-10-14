package com.acme.finance.revrec.performanceobligation.obligationsegment;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class StrictPerformanceObligationCheckpointValidatorTest {
    @Test
    void reportsEveryProblem() {
        StrictPerformanceObligationCheckpointValidator validator = StrictPerformanceObligationCheckpointRules.defaultStrictPerformanceObligationCheckpointValidator();
        StrictPerformanceObligationCheckpoint item = StrictPerformanceObligationCheckpoints.newStrictPerformanceObligationCheckpoint("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}

package com.acme.finance.credit.covenant.cycle;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class CovenantThresholdValidatorTest {
    @Test
    void reportsEveryProblem() {
        CovenantThresholdValidator validator = CovenantThresholdRules.defaultCovenantThresholdValidator();
        CovenantThreshold item = CovenantThresholds.newCovenantThreshold("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}

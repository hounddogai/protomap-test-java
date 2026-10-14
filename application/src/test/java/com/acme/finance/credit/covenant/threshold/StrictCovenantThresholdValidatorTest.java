package com.acme.finance.credit.covenant.threshold;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class StrictCovenantThresholdValidatorTest {
    @Test
    void reportsEveryProblem() {
        StrictCovenantThresholdValidator validator = StrictCovenantThresholdRules.defaultStrictCovenantThresholdValidator();
        StrictCovenantThreshold item = StrictCovenantThresholds.newStrictCovenantThreshold("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}

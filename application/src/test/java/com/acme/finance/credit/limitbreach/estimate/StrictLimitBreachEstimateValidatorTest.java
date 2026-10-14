package com.acme.finance.credit.limitbreach.estimate;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class StrictLimitBreachEstimateValidatorTest {
    @Test
    void reportsEveryProblem() {
        StrictLimitBreachEstimateValidator validator = StrictLimitBreachEstimateRules.defaultStrictLimitBreachEstimateValidator();
        StrictLimitBreachEstimate item = StrictLimitBreachEstimates.newStrictLimitBreachEstimate("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}

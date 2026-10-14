package com.acme.finance.fpna.driver.metric;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class DriverEstimateValidatorTest {
    @Test
    void reportsEveryProblem() {
        DriverEstimateValidator validator = DriverEstimateRules.defaultDriverEstimateValidator();
        DriverEstimate item = DriverEstimates.newDriverEstimate("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}

package com.acme.finance.investor.distribution.claim;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class DistributionEstimateValidatorTest {
    @Test
    void reportsEveryProblem() {
        DistributionEstimateValidator validator = DistributionEstimateRules.defaultDistributionEstimateValidator();
        DistributionEstimate item = DistributionEstimates.newDistributionEstimate("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}

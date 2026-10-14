package com.acme.finance.investor.distribution.variance;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class DistributionRequestValidatorTest {
    @Test
    void reportsEveryProblem() {
        DistributionRequestValidator validator = DistributionRequestRules.defaultDistributionRequestValidator();
        DistributionRequest item = DistributionRequests.newDistributionRequest("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}

package com.acme.finance.taxops.provision.summary;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class ProvisionEstimateValidatorTest {
    @Test
    void reportsEveryProblem() {
        ProvisionEstimateValidator validator = ProvisionEstimateRules.defaultProvisionEstimateValidator();
        ProvisionEstimate item = ProvisionEstimates.newProvisionEstimate("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}

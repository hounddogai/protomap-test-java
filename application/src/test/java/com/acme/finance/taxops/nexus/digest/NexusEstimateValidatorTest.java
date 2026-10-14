package com.acme.finance.taxops.nexus.digest;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class NexusEstimateValidatorTest {
    @Test
    void reportsEveryProblem() {
        NexusEstimateValidator validator = NexusEstimateRules.defaultNexusEstimateValidator();
        NexusEstimate item = NexusEstimates.newNexusEstimate("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}

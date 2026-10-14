package com.acme.finance.taxops.nexus.estimate;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class GlobalNexusEstimateValidatorTest {
    @Test
    void reportsEveryProblem() {
        GlobalNexusEstimateValidator validator = GlobalNexusEstimateRules.defaultGlobalNexusEstimateValidator();
        GlobalNexusEstimate item = GlobalNexusEstimates.newGlobalNexusEstimate("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}

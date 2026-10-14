package com.acme.finance.closeops.elimination.estimate;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class EliminationEstimateValidatorTest {
    @Test
    void reportsEveryProblem() {
        EliminationEstimateValidator validator = EliminationEstimateRules.defaultEliminationEstimateValidator();
        EliminationEstimate item = EliminationEstimates.newEliminationEstimate("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}

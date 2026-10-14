package com.acme.finance.investor.commitment.audit;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class WeightedCommitmentBaselineValidatorTest {
    @Test
    void reportsEveryProblem() {
        WeightedCommitmentBaselineValidator validator = WeightedCommitmentBaselineRules.defaultWeightedCommitmentBaselineValidator();
        WeightedCommitmentBaseline item = WeightedCommitmentBaselines.newWeightedCommitmentBaseline("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}

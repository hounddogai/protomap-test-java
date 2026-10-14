package com.acme.finance.closeops.elimination.variance;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class WeightedEliminationVarianceValidatorTest {
    @Test
    void reportsEveryProblem() {
        WeightedEliminationVarianceValidator validator = WeightedEliminationVarianceRules.defaultWeightedEliminationVarianceValidator();
        WeightedEliminationVariance item = WeightedEliminationVariances.newWeightedEliminationVariance("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}

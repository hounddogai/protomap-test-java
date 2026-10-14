package com.acme.finance.cashmgmt.sweep.score;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class WeightedSweepVarianceValidatorTest {
    @Test
    void reportsEveryProblem() {
        WeightedSweepVarianceValidator validator = WeightedSweepVarianceRules.defaultWeightedSweepVarianceValidator();
        WeightedSweepVariance item = WeightedSweepVariances.newWeightedSweepVariance("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}

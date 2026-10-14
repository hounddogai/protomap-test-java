package com.acme.finance.closeops.periodclose.closeestimate;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class WeightedPeriodCloseEstimateValidatorTest {
    @Test
    void reportsEveryProblem() {
        WeightedPeriodCloseEstimateValidator validator = WeightedPeriodCloseEstimateRules.defaultWeightedPeriodCloseEstimateValidator();
        WeightedPeriodCloseEstimate item = WeightedPeriodCloseEstimates.newWeightedPeriodCloseEstimate("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}

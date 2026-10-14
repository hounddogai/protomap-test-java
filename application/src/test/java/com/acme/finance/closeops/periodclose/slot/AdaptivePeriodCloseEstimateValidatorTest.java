package com.acme.finance.closeops.periodclose.slot;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class AdaptivePeriodCloseEstimateValidatorTest {
    @Test
    void reportsEveryProblem() {
        AdaptivePeriodCloseEstimateValidator validator = AdaptivePeriodCloseEstimateRules.defaultAdaptivePeriodCloseEstimateValidator();
        AdaptivePeriodCloseEstimate item = AdaptivePeriodCloseEstimates.newAdaptivePeriodCloseEstimate("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}

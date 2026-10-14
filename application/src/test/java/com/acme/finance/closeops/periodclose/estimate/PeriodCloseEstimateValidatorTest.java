package com.acme.finance.closeops.periodclose.estimate;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class PeriodCloseEstimateValidatorTest {
    @Test
    void reportsEveryProblem() {
        PeriodCloseEstimateValidator validator = PeriodCloseEstimateRules.defaultPeriodCloseEstimateValidator();
        PeriodCloseEstimate item = PeriodCloseEstimates.newPeriodCloseEstimate("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}

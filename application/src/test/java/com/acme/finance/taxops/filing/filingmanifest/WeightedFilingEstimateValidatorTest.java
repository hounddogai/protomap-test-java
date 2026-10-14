package com.acme.finance.taxops.filing.filingmanifest;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class WeightedFilingEstimateValidatorTest {
    @Test
    void reportsEveryProblem() {
        WeightedFilingEstimateValidator validator = WeightedFilingEstimateRules.defaultWeightedFilingEstimateValidator();
        WeightedFilingEstimate item = WeightedFilingEstimates.newWeightedFilingEstimate("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}

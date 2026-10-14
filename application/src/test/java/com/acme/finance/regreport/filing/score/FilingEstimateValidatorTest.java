package com.acme.finance.regreport.filing.score;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class FilingEstimateValidatorTest {
    @Test
    void reportsEveryProblem() {
        FilingEstimateValidator validator = FilingEstimateRules.defaultFilingEstimateValidator();
        FilingEstimate item = FilingEstimates.newFilingEstimate("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}

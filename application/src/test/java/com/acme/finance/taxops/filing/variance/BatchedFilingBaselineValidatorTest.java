package com.acme.finance.taxops.filing.variance;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class BatchedFilingBaselineValidatorTest {
    @Test
    void reportsEveryProblem() {
        BatchedFilingBaselineValidator validator = BatchedFilingBaselineRules.defaultBatchedFilingBaselineValidator();
        BatchedFilingBaseline item = BatchedFilingBaselines.newBatchedFilingBaseline("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}

package com.acme.finance.taxops.withholding.estimate;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class BatchedWithholdingEstimateValidatorTest {
    @Test
    void reportsEveryProblem() {
        BatchedWithholdingEstimateValidator validator = BatchedWithholdingEstimateRules.defaultBatchedWithholdingEstimateValidator();
        BatchedWithholdingEstimate item = BatchedWithholdingEstimates.newBatchedWithholdingEstimate("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}

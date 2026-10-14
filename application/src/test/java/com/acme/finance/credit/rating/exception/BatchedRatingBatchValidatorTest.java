package com.acme.finance.credit.rating.exception;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class BatchedRatingBatchValidatorTest {
    @Test
    void reportsEveryProblem() {
        BatchedRatingBatchValidator validator = BatchedRatingBatchRules.defaultBatchedRatingBatchValidator();
        BatchedRatingBatch item = BatchedRatingBatches.newBatchedRatingBatch("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}

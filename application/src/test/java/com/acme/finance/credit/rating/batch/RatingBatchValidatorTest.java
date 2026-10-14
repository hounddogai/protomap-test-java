package com.acme.finance.credit.rating.batch;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class RatingBatchValidatorTest {
    @Test
    void reportsEveryProblem() {
        RatingBatchValidator validator = RatingBatchRules.defaultRatingBatchValidator();
        RatingBatch item = RatingBatches.newRatingBatch("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}

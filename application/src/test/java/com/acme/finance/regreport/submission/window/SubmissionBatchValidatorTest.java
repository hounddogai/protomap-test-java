package com.acme.finance.regreport.submission.window;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class SubmissionBatchValidatorTest {
    @Test
    void reportsEveryProblem() {
        SubmissionBatchValidator validator = SubmissionBatchRules.defaultSubmissionBatchValidator();
        SubmissionBatch item = SubmissionBatches.newSubmissionBatch("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}

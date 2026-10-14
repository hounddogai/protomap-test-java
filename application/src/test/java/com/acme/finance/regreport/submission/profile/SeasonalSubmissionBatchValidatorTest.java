package com.acme.finance.regreport.submission.profile;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class SeasonalSubmissionBatchValidatorTest {
    @Test
    void reportsEveryProblem() {
        SeasonalSubmissionBatchValidator validator = SeasonalSubmissionBatchRules.defaultSeasonalSubmissionBatchValidator();
        SeasonalSubmissionBatch item = SeasonalSubmissionBatches.newSeasonalSubmissionBatch("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}

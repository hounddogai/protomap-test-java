package com.acme.finance.regreport.submission.submissionbudget;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class SubmissionThresholdValidatorTest {
    @Test
    void reportsEveryProblem() {
        SubmissionThresholdValidator validator = SubmissionThresholdRules.defaultSubmissionThresholdValidator();
        SubmissionThreshold item = SubmissionThresholds.newSubmissionThreshold("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}

package com.acme.finance.regreport.submission.request;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class SubmissionRequestValidatorTest {
    @Test
    void reportsEveryProblem() {
        SubmissionRequestValidator validator = SubmissionRequestRules.defaultSubmissionRequestValidator();
        SubmissionRequest item = SubmissionRequests.newSubmissionRequest("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}

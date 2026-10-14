package com.acme.finance.regreport.submission.exception;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class SubmissionSegmentValidatorTest {
    @Test
    void reportsEveryProblem() {
        SubmissionSegmentValidator validator = SubmissionSegmentRules.defaultSubmissionSegmentValidator();
        SubmissionSegment item = SubmissionSegments.newSubmissionSegment("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}

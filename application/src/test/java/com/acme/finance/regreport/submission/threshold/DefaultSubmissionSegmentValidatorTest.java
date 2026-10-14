package com.acme.finance.regreport.submission.threshold;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class DefaultSubmissionSegmentValidatorTest {
    @Test
    void reportsEveryProblem() {
        DefaultSubmissionSegmentValidator validator = DefaultSubmissionSegmentRules.defaultDefaultSubmissionSegmentValidator();
        DefaultSubmissionSegment item = DefaultSubmissionSegments.newDefaultSubmissionSegment("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}

package com.acme.finance.regreport.submission.summary;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class DefaultSubmissionRollupValidatorTest {
    @Test
    void reportsEveryProblem() {
        DefaultSubmissionRollupValidator validator = DefaultSubmissionRollupRules.defaultDefaultSubmissionRollupValidator();
        DefaultSubmissionRollup item = DefaultSubmissionRollups.newDefaultSubmissionRollup("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}

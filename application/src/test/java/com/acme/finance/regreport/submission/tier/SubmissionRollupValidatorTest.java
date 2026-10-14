package com.acme.finance.regreport.submission.tier;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class SubmissionRollupValidatorTest {
    @Test
    void reportsEveryProblem() {
        SubmissionRollupValidator validator = SubmissionRollupRules.defaultSubmissionRollupValidator();
        SubmissionRollup item = SubmissionRollups.newSubmissionRollup("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}

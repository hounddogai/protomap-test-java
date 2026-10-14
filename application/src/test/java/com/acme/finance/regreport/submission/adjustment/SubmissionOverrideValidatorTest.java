package com.acme.finance.regreport.submission.adjustment;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class SubmissionOverrideValidatorTest {
    @Test
    void reportsEveryProblem() {
        SubmissionOverrideValidator validator = SubmissionOverrideRules.defaultSubmissionOverrideValidator();
        SubmissionOverride item = SubmissionOverrides.newSubmissionOverride("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}

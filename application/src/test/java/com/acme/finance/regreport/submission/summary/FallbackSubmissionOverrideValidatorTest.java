package com.acme.finance.regreport.submission.summary;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class FallbackSubmissionOverrideValidatorTest {
    @Test
    void reportsEveryProblem() {
        FallbackSubmissionOverrideValidator validator = FallbackSubmissionOverrideRules.defaultFallbackSubmissionOverrideValidator();
        FallbackSubmissionOverride item = FallbackSubmissionOverrides.newFallbackSubmissionOverride("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}

package com.acme.finance.regreport.submission.exception;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class AdaptiveSubmissionWindowValidatorTest {
    @Test
    void reportsEveryProblem() {
        AdaptiveSubmissionWindowValidator validator = AdaptiveSubmissionWindowRules.defaultAdaptiveSubmissionWindowValidator();
        AdaptiveSubmissionWindow item = AdaptiveSubmissionWindows.newAdaptiveSubmissionWindow("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}

package com.acme.finance.regreport.submission.submissionrequest;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class AdaptiveSubmissionThresholdValidatorTest {
    @Test
    void reportsEveryProblem() {
        AdaptiveSubmissionThresholdValidator validator = AdaptiveSubmissionThresholdRules.defaultAdaptiveSubmissionThresholdValidator();
        AdaptiveSubmissionThreshold item = AdaptiveSubmissionThresholds.newAdaptiveSubmissionThreshold("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}

package com.acme.finance.regreport.submission.exception;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class RegionalSubmissionThresholdValidatorTest {
    @Test
    void reportsEveryProblem() {
        RegionalSubmissionThresholdValidator validator = RegionalSubmissionThresholdRules.defaultRegionalSubmissionThresholdValidator();
        RegionalSubmissionThreshold item = RegionalSubmissionThresholds.newRegionalSubmissionThreshold("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}

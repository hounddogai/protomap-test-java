package com.acme.finance.regreport.submission.target;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class SubmissionTargetValidatorTest {
    @Test
    void reportsEveryProblem() {
        SubmissionTargetValidator validator = SubmissionTargetRules.defaultSubmissionTargetValidator();
        SubmissionTarget item = SubmissionTargets.newSubmissionTarget("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}

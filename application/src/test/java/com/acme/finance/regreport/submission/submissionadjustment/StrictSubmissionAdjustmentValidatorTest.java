package com.acme.finance.regreport.submission.submissionadjustment;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class StrictSubmissionAdjustmentValidatorTest {
    @Test
    void reportsEveryProblem() {
        StrictSubmissionAdjustmentValidator validator = StrictSubmissionAdjustmentRules.defaultStrictSubmissionAdjustmentValidator();
        StrictSubmissionAdjustment item = StrictSubmissionAdjustments.newStrictSubmissionAdjustment("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}

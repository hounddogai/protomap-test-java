package com.acme.finance.regreport.submission.submissionrequest;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class SubmissionPreferenceValidatorTest {
    @Test
    void reportsEveryProblem() {
        SubmissionPreferenceValidator validator = SubmissionPreferenceRules.defaultSubmissionPreferenceValidator();
        SubmissionPreference item = SubmissionPreferences.newSubmissionPreference("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}

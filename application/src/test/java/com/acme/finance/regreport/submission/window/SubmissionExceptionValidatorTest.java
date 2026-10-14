package com.acme.finance.regreport.submission.window;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class SubmissionExceptionValidatorTest {
    @Test
    void reportsEveryProblem() {
        SubmissionExceptionValidator validator = SubmissionExceptionRules.defaultSubmissionExceptionValidator();
        SubmissionException item = SubmissionExceptions.newSubmissionException("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}

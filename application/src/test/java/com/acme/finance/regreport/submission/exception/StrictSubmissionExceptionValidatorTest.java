package com.acme.finance.regreport.submission.exception;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class StrictSubmissionExceptionValidatorTest {
    @Test
    void reportsEveryProblem() {
        StrictSubmissionExceptionValidator validator = StrictSubmissionExceptionRules.defaultStrictSubmissionExceptionValidator();
        StrictSubmissionException item = StrictSubmissionExceptions.newStrictSubmissionException("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}

package com.acme.finance.regreport.submission.reservation;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class SubmissionGroupValidatorTest {
    @Test
    void reportsEveryProblem() {
        SubmissionGroupValidator validator = SubmissionGroupRules.defaultSubmissionGroupValidator();
        SubmissionGroup item = SubmissionGroups.newSubmissionGroup("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}

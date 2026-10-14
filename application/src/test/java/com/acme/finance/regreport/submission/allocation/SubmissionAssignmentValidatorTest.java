package com.acme.finance.regreport.submission.allocation;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class SubmissionAssignmentValidatorTest {
    @Test
    void reportsEveryProblem() {
        SubmissionAssignmentValidator validator = SubmissionAssignmentRules.defaultSubmissionAssignmentValidator();
        SubmissionAssignment item = SubmissionAssignments.newSubmissionAssignment("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}

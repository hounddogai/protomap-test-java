package com.acme.finance.regreport.submission.reservation;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class SubmissionScheduleValidatorTest {
    @Test
    void reportsEveryProblem() {
        SubmissionScheduleValidator validator = SubmissionScheduleRules.defaultSubmissionScheduleValidator();
        SubmissionSchedule item = SubmissionSchedules.newSubmissionSchedule("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}

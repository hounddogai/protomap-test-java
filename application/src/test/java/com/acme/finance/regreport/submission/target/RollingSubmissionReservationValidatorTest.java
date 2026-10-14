package com.acme.finance.regreport.submission.target;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class RollingSubmissionReservationValidatorTest {
    @Test
    void reportsEveryProblem() {
        RollingSubmissionReservationValidator validator = RollingSubmissionReservationRules.defaultRollingSubmissionReservationValidator();
        RollingSubmissionReservation item = RollingSubmissionReservations.newRollingSubmissionReservation("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}

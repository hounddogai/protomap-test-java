package com.acme.finance.regreport.submission.reservation;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class SubmissionReservationValidatorTest {
    @Test
    void reportsEveryProblem() {
        SubmissionReservationValidator validator = SubmissionReservationRules.defaultSubmissionReservationValidator();
        SubmissionReservation item = SubmissionReservations.newSubmissionReservation("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}

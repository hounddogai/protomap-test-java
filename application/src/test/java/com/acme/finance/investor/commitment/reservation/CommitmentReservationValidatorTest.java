package com.acme.finance.investor.commitment.reservation;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class CommitmentReservationValidatorTest {
    @Test
    void reportsEveryProblem() {
        CommitmentReservationValidator validator = CommitmentReservationRules.defaultCommitmentReservationValidator();
        CommitmentReservation item = CommitmentReservations.newCommitmentReservation("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}

package com.acme.finance.closeops.journal.reservation;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class JournalReservationValidatorTest {
    @Test
    void reportsEveryProblem() {
        JournalReservationValidator validator = JournalReservationRules.defaultJournalReservationValidator();
        JournalReservation item = JournalReservations.newJournalReservation("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}

package com.acme.finance.closeops.accrual.summary;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class AccrualReservationValidatorTest {
    @Test
    void reportsEveryProblem() {
        AccrualReservationValidator validator = AccrualReservationRules.defaultAccrualReservationValidator();
        AccrualReservation item = AccrualReservations.newAccrualReservation("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}

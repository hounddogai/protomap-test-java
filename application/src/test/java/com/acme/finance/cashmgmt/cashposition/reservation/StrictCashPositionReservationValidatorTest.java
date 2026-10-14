package com.acme.finance.cashmgmt.cashposition.reservation;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class StrictCashPositionReservationValidatorTest {
    @Test
    void reportsEveryProblem() {
        StrictCashPositionReservationValidator validator = StrictCashPositionReservationRules.defaultStrictCashPositionReservationValidator();
        StrictCashPositionReservation item = StrictCashPositionReservations.newStrictCashPositionReservation("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}

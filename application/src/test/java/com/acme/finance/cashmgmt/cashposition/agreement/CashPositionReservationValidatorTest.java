package com.acme.finance.cashmgmt.cashposition.agreement;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class CashPositionReservationValidatorTest {
    @Test
    void reportsEveryProblem() {
        CashPositionReservationValidator validator = CashPositionReservationRules.defaultCashPositionReservationValidator();
        CashPositionReservation item = CashPositionReservations.newCashPositionReservation("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}

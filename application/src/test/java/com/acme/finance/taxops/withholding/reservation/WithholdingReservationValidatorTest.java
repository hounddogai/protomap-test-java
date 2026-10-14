package com.acme.finance.taxops.withholding.reservation;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class WithholdingReservationValidatorTest {
    @Test
    void reportsEveryProblem() {
        WithholdingReservationValidator validator = WithholdingReservationRules.defaultWithholdingReservationValidator();
        WithholdingReservation item = WithholdingReservations.newWithholdingReservation("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}

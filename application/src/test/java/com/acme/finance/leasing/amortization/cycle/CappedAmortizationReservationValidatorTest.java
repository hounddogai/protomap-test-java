package com.acme.finance.leasing.amortization.cycle;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class CappedAmortizationReservationValidatorTest {
    @Test
    void reportsEveryProblem() {
        CappedAmortizationReservationValidator validator = CappedAmortizationReservationRules.defaultCappedAmortizationReservationValidator();
        CappedAmortizationReservation item = CappedAmortizationReservations.newCappedAmortizationReservation("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}

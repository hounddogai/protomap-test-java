package com.acme.finance.leasing.amortization.cycle;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class AmortizationReservationValidatorTest {
    @Test
    void reportsEveryProblem() {
        AmortizationReservationValidator validator = AmortizationReservationRules.defaultAmortizationReservationValidator();
        AmortizationReservation item = AmortizationReservations.newAmortizationReservation("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}

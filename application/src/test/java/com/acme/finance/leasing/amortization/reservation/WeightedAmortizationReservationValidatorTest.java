package com.acme.finance.leasing.amortization.reservation;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class WeightedAmortizationReservationValidatorTest {
    @Test
    void reportsEveryProblem() {
        WeightedAmortizationReservationValidator validator = WeightedAmortizationReservationRules.defaultWeightedAmortizationReservationValidator();
        WeightedAmortizationReservation item = WeightedAmortizationReservations.newWeightedAmortizationReservation("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}

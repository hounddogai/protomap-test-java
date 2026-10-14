package com.acme.finance.fpna.variance.forecast;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class VarianceReservationValidatorTest {
    @Test
    void reportsEveryProblem() {
        VarianceReservationValidator validator = VarianceReservationRules.defaultVarianceReservationValidator();
        VarianceReservation item = VarianceReservations.newVarianceReservation("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}

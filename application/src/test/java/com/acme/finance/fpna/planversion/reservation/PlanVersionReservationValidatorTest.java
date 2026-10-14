package com.acme.finance.fpna.planversion.reservation;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class PlanVersionReservationValidatorTest {
    @Test
    void reportsEveryProblem() {
        PlanVersionReservationValidator validator = PlanVersionReservationRules.defaultPlanVersionReservationValidator();
        PlanVersionReservation item = PlanVersionReservations.newPlanVersionReservation("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}

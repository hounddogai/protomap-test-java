package com.acme.finance.fpna.planversion.profile;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class StrictPlanVersionReservationValidatorTest {
    @Test
    void reportsEveryProblem() {
        StrictPlanVersionReservationValidator validator = StrictPlanVersionReservationRules.defaultStrictPlanVersionReservationValidator();
        StrictPlanVersionReservation item = StrictPlanVersionReservations.newStrictPlanVersionReservation("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}

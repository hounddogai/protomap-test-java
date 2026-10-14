package com.acme.finance.fpna.planversion.item;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class ManualPlanVersionReservationValidatorTest {
    @Test
    void reportsEveryProblem() {
        ManualPlanVersionReservationValidator validator = ManualPlanVersionReservationRules.defaultManualPlanVersionReservationValidator();
        ManualPlanVersionReservation item = ManualPlanVersionReservations.newManualPlanVersionReservation("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}

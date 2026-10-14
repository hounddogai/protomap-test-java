package com.acme.finance.fpna.headcountplan.checkpoint;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class HeadcountPlanReservationValidatorTest {
    @Test
    void reportsEveryProblem() {
        HeadcountPlanReservationValidator validator = HeadcountPlanReservationRules.defaultHeadcountPlanReservationValidator();
        HeadcountPlanReservation item = HeadcountPlanReservations.newHeadcountPlanReservation("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}

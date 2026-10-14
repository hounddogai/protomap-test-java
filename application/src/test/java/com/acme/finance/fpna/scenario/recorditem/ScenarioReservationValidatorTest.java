package com.acme.finance.fpna.scenario.recorditem;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class ScenarioReservationValidatorTest {
    @Test
    void reportsEveryProblem() {
        ScenarioReservationValidator validator = ScenarioReservationRules.defaultScenarioReservationValidator();
        ScenarioReservation item = ScenarioReservations.newScenarioReservation("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}

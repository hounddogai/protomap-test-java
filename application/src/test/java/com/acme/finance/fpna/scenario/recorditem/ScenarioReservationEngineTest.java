package com.acme.finance.fpna.scenario.recorditem;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ScenarioReservationEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        ScenarioReservationEngine engine = ScenarioReservationEngines.defaultScenarioReservationEngine();
        ScenarioReservation item = ScenarioReservations.newScenarioReservation("code-29", "title-639");
        double result = engine.evaluate(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}

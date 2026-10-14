package com.acme.finance.fpna.planversion.profile;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class StrictPlanVersionReservationEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        StrictPlanVersionReservationEngine engine = StrictPlanVersionReservationEngines.defaultStrictPlanVersionReservationEngine();
        StrictPlanVersionReservation item = StrictPlanVersionReservations.newStrictPlanVersionReservation("code-878", "title-516");
        double result = engine.compute(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}

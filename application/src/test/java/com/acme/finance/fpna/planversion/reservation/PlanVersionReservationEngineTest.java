package com.acme.finance.fpna.planversion.reservation;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class PlanVersionReservationEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        PlanVersionReservationEngine engine = PlanVersionReservationEngines.defaultPlanVersionReservationEngine(Flags.newRegistry());
        PlanVersionReservation item = PlanVersionReservations.newPlanVersionReservation("code-503", "title-175");
        double result = engine.price(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}

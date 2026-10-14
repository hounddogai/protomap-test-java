package com.acme.finance.cashmgmt.sweep.sweeppolicy;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class SweepReservationEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        SweepReservationEngine engine = SweepReservationEngines.defaultSweepReservationEngine();
        SweepReservation item = SweepReservations.newSweepReservation("code-209", "label-103");
        double result = engine.price(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}

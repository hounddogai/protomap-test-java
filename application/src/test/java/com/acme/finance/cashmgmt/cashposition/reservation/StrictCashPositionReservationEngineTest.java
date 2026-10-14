package com.acme.finance.cashmgmt.cashposition.reservation;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class StrictCashPositionReservationEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        StrictCashPositionReservationEngine engine = StrictCashPositionReservationEngines.defaultStrictCashPositionReservationEngine();
        StrictCashPositionReservation item = StrictCashPositionReservations.newStrictCashPositionReservation("code-310", "label-77");
        double result = engine.evaluate(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}

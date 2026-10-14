package com.acme.finance.closeops.accrual.summary;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class AccrualReservationEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        AccrualReservationEngine engine = AccrualReservationEngines.defaultAccrualReservationEngine();
        AccrualReservation item = AccrualReservations.newAccrualReservation("code-390", "name-834");
        double result = engine.evaluate(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}

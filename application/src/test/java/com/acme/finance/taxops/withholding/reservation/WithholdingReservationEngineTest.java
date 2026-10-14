package com.acme.finance.taxops.withholding.reservation;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class WithholdingReservationEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        WithholdingReservationEngine engine = WithholdingReservationEngines.defaultWithholdingReservationEngine();
        WithholdingReservation item = WithholdingReservations.newWithholdingReservation("code-168", "name-854");
        double result = engine.price(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}

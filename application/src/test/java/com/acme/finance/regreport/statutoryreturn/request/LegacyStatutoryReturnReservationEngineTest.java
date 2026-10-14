package com.acme.finance.regreport.statutoryreturn.request;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class LegacyStatutoryReturnReservationEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        LegacyStatutoryReturnReservationEngine engine = LegacyStatutoryReturnReservationEngines.defaultLegacyStatutoryReturnReservationEngine();
        LegacyStatutoryReturnReservation item = LegacyStatutoryReturnReservations.newLegacyStatutoryReturnReservation("code-638", "name-120");
        double result = engine.compute(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}

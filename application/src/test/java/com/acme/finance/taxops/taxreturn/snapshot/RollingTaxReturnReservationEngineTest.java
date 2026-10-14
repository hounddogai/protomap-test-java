package com.acme.finance.taxops.taxreturn.snapshot;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class RollingTaxReturnReservationEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        RollingTaxReturnReservationEngine engine = RollingTaxReturnReservationEngines.defaultRollingTaxReturnReservationEngine();
        RollingTaxReturnReservation item = RollingTaxReturnReservations.newRollingTaxReturnReservation("code-647", "name-566");
        double result = engine.evaluate(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}

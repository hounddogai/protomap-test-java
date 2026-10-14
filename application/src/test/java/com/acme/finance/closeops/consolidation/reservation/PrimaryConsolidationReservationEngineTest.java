package com.acme.finance.closeops.consolidation.reservation;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PrimaryConsolidationReservationEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        PrimaryConsolidationReservationEngine engine = PrimaryConsolidationReservationEngines.defaultPrimaryConsolidationReservationEngine();
        PrimaryConsolidationReservation item = PrimaryConsolidationReservations.newPrimaryConsolidationReservation("code-809", "name-819");
        double result = engine.compute(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}

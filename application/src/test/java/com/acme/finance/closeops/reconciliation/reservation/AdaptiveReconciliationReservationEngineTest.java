package com.acme.finance.closeops.reconciliation.reservation;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class AdaptiveReconciliationReservationEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        AdaptiveReconciliationReservationEngine engine = AdaptiveReconciliationReservationEngines.defaultAdaptiveReconciliationReservationEngine();
        AdaptiveReconciliationReservation item = AdaptiveReconciliationReservations.newAdaptiveReconciliationReservation("code-151", "title-190");
        double result = engine.compute(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}

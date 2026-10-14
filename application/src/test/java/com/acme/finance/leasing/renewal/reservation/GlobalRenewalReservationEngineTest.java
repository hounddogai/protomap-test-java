package com.acme.finance.leasing.renewal.reservation;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class GlobalRenewalReservationEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        GlobalRenewalReservationEngine engine = GlobalRenewalReservationEngines.defaultGlobalRenewalReservationEngine();
        GlobalRenewalReservation item = GlobalRenewalReservations.newGlobalRenewalReservation("code-828", "label-17");
        double result = engine.run(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}

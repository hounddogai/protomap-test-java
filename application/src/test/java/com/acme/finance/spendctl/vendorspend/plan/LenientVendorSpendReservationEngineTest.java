package com.acme.finance.spendctl.vendorspend.plan;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class LenientVendorSpendReservationEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        LenientVendorSpendReservationEngine engine = LenientVendorSpendReservationEngines.defaultLenientVendorSpendReservationEngine();
        LenientVendorSpendReservation item = LenientVendorSpendReservations.newLenientVendorSpendReservation("code-908", "label-539");
        double result = engine.compute(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}

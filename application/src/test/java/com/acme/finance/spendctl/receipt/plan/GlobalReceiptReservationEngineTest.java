package com.acme.finance.spendctl.receipt.plan;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class GlobalReceiptReservationEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        GlobalReceiptReservationEngine engine = GlobalReceiptReservationEngines.defaultGlobalReceiptReservationEngine();
        GlobalReceiptReservation item = GlobalReceiptReservations.newGlobalReceiptReservation("code-496", "label-73");
        double result = engine.compute(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}

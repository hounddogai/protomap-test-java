package com.acme.finance.spendctl.receipt.quota;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class RollingReceiptReservationEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        RollingReceiptReservationEngine engine = RollingReceiptReservationEngines.defaultRollingReceiptReservationEngine();
        RollingReceiptReservation item = RollingReceiptReservations.newRollingReceiptReservation("code-864", "title-245");
        double result = engine.compute(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}

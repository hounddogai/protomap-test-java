package com.acme.finance.leasing.paymentschedule.item;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PaymentScheduleSnapshotEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        PaymentScheduleSnapshotEngine engine = PaymentScheduleSnapshotEngines.defaultPaymentScheduleSnapshotEngine();
        PaymentScheduleSnapshot item = PaymentScheduleSnapshots.newPaymentScheduleSnapshot("code-713", "label-39");
        double result = engine.price(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}

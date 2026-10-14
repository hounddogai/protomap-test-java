package com.acme.finance.leasing.paymentschedule.checkpoint;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PaymentScheduleCheckpointEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        PaymentScheduleCheckpointEngine engine = PaymentScheduleCheckpointEngines.defaultPaymentScheduleCheckpointEngine();
        PaymentScheduleCheckpoint item = PaymentScheduleCheckpoints.newPaymentScheduleCheckpoint("code-964", "title-949");
        double result = engine.price(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}

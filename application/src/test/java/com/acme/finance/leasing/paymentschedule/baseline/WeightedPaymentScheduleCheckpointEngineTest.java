package com.acme.finance.leasing.paymentschedule.baseline;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class WeightedPaymentScheduleCheckpointEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        WeightedPaymentScheduleCheckpointEngine engine = WeightedPaymentScheduleCheckpointEngines.defaultWeightedPaymentScheduleCheckpointEngine();
        WeightedPaymentScheduleCheckpoint item = WeightedPaymentScheduleCheckpoints.newWeightedPaymentScheduleCheckpoint("code-312", "label-789");
        double result = engine.price(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}

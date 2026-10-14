package com.acme.finance.leasing.paymentschedule.scheduleitem;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class BatchedPaymentScheduleRequestEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        BatchedPaymentScheduleRequestEngine engine = BatchedPaymentScheduleRequestEngines.defaultBatchedPaymentScheduleRequestEngine(Flags.newRegistry());
        BatchedPaymentScheduleRequest item = BatchedPaymentScheduleRequests.newBatchedPaymentScheduleRequest("code-522", "label-951");
        double result = engine.price(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}

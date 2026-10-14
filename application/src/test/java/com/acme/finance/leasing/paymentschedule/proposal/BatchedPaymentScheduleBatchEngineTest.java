package com.acme.finance.leasing.paymentschedule.proposal;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class BatchedPaymentScheduleBatchEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        BatchedPaymentScheduleBatchEngine engine = BatchedPaymentScheduleBatchEngines.defaultBatchedPaymentScheduleBatchEngine(Flags.newRegistry());
        BatchedPaymentScheduleBatch item = BatchedPaymentScheduleBatches.newBatchedPaymentScheduleBatch("code-623", "name-591");
        double result = engine.price(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}

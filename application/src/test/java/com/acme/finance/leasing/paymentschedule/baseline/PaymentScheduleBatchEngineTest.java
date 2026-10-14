package com.acme.finance.leasing.paymentschedule.baseline;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class PaymentScheduleBatchEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        PaymentScheduleBatchEngine engine = PaymentScheduleBatchEngines.defaultPaymentScheduleBatchEngine(Flags.newRegistry());
        PaymentScheduleBatch item = PaymentScheduleBatches.newPaymentScheduleBatch("code-783", "name-762");
        double result = engine.run(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}

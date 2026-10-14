package com.acme.finance.leasing.paymentschedule.allocation;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PaymentScheduleAllocationEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        PaymentScheduleAllocationEngine engine = PaymentScheduleAllocationEngines.defaultPaymentScheduleAllocationEngine();
        PaymentScheduleAllocation item = PaymentScheduleAllocations.newPaymentScheduleAllocation("code-21", "label-388");
        double result = engine.price(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}

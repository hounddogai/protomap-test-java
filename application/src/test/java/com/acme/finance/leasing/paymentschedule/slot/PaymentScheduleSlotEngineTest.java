package com.acme.finance.leasing.paymentschedule.slot;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PaymentScheduleSlotEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        PaymentScheduleSlotEngine engine = PaymentScheduleSlotEngines.defaultPaymentScheduleSlotEngine();
        PaymentScheduleSlot item = PaymentScheduleSlots.newPaymentScheduleSlot("code-529", "name-743");
        double result = engine.compute(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}

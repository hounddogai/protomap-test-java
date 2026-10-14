package com.acme.finance.leasing.paymentschedule.score;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PaymentScheduleEntryEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        PaymentScheduleEntryEngine engine = PaymentScheduleEntryEngines.defaultPaymentScheduleEntryEngine();
        PaymentScheduleEntry item = PaymentScheduleEntries.newPaymentScheduleEntry("code-35", "name-29");
        double result = engine.evaluate(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}

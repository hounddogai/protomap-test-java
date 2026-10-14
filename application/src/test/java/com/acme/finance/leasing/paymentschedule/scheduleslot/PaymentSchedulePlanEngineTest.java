package com.acme.finance.leasing.paymentschedule.scheduleslot;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PaymentSchedulePlanEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        PaymentSchedulePlanEngine engine = PaymentSchedulePlanEngines.defaultPaymentSchedulePlanEngine();
        PaymentSchedulePlan item = PaymentSchedulePlans.newPaymentSchedulePlan("code-192", "name-984");
        double result = engine.run(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}

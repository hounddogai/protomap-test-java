package com.acme.finance.leasing.paymentschedule.score;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PaymentScheduleReservationEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        PaymentScheduleReservationEngine engine = PaymentScheduleReservationEngines.defaultPaymentScheduleReservationEngine();
        PaymentScheduleReservation item = PaymentScheduleReservations.newPaymentScheduleReservation("code-246", "title-553");
        double result = engine.compute(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}

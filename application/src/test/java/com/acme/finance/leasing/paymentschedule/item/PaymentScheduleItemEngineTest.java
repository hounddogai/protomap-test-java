package com.acme.finance.leasing.paymentschedule.item;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class PaymentScheduleItemEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        PaymentScheduleItemEngine engine = PaymentScheduleItemEngines.defaultPaymentScheduleItemEngine(Flags.newRegistry());
        PaymentScheduleItem item = PaymentScheduleItems.newPaymentScheduleItem("code-323", "name-623");
        double result = engine.price(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}

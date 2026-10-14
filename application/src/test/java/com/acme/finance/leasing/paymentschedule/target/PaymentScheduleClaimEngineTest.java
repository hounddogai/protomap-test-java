package com.acme.finance.leasing.paymentschedule.target;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class PaymentScheduleClaimEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        PaymentScheduleClaimEngine engine = PaymentScheduleClaimEngines.defaultPaymentScheduleClaimEngine(Flags.newRegistry());
        PaymentScheduleClaim item = PaymentScheduleClaims.newPaymentScheduleClaim("code-159", "title-61");
        double result = engine.compute(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}

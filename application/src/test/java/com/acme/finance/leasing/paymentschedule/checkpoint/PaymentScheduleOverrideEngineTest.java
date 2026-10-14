package com.acme.finance.leasing.paymentschedule.checkpoint;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class PaymentScheduleOverrideEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        PaymentScheduleOverrideEngine engine = PaymentScheduleOverrideEngines.defaultPaymentScheduleOverrideEngine(Flags.newRegistry());
        PaymentScheduleOverride item = PaymentScheduleOverrides.newPaymentScheduleOverride("code-343", "title-815");
        double result = engine.run(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}

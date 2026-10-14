package com.acme.finance.leasing.paymentschedule.window;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class PaymentScheduleMilestoneEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        PaymentScheduleMilestoneEngine engine = PaymentScheduleMilestoneEngines.defaultPaymentScheduleMilestoneEngine(Flags.newRegistry());
        PaymentScheduleMilestone item = PaymentScheduleMilestones.newPaymentScheduleMilestone("code-886", "label-798");
        double result = engine.compute(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}

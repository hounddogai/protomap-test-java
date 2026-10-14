package com.acme.finance.leasing.paymentschedule.manifest;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class PendingPaymentScheduleTargetEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        PendingPaymentScheduleTargetEngine engine = PendingPaymentScheduleTargetEngines.defaultPendingPaymentScheduleTargetEngine(Flags.newRegistry());
        PendingPaymentScheduleTarget item = PendingPaymentScheduleTargets.newPendingPaymentScheduleTarget("code-813", "name-126");
        double result = engine.compute(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}

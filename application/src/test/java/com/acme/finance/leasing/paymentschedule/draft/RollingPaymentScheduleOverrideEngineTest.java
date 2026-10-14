package com.acme.finance.leasing.paymentschedule.draft;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class RollingPaymentScheduleOverrideEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        RollingPaymentScheduleOverrideEngine engine = RollingPaymentScheduleOverrideEngines.defaultRollingPaymentScheduleOverrideEngine(Flags.newRegistry());
        RollingPaymentScheduleOverride item = RollingPaymentScheduleOverrides.newRollingPaymentScheduleOverride("code-296", "title-652");
        double result = engine.evaluate(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}

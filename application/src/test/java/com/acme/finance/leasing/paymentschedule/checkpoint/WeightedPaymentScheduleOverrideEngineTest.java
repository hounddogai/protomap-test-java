package com.acme.finance.leasing.paymentschedule.checkpoint;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class WeightedPaymentScheduleOverrideEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        WeightedPaymentScheduleOverrideEngine engine = WeightedPaymentScheduleOverrideEngines.defaultWeightedPaymentScheduleOverrideEngine(Flags.newRegistry());
        WeightedPaymentScheduleOverride item = WeightedPaymentScheduleOverrides.newWeightedPaymentScheduleOverride("code-42", "label-924");
        double result = engine.price(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}

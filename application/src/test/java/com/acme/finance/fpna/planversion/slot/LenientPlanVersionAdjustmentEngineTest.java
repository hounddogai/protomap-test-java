package com.acme.finance.fpna.planversion.slot;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class LenientPlanVersionAdjustmentEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        LenientPlanVersionAdjustmentEngine engine = LenientPlanVersionAdjustmentEngines.defaultLenientPlanVersionAdjustmentEngine(Flags.newRegistry());
        LenientPlanVersionAdjustment item = LenientPlanVersionAdjustments.newLenientPlanVersionAdjustment("code-616", "name-141");
        double result = engine.evaluate(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}

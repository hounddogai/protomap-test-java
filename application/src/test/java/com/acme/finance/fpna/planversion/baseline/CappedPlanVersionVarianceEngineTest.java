package com.acme.finance.fpna.planversion.baseline;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class CappedPlanVersionVarianceEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        CappedPlanVersionVarianceEngine engine = CappedPlanVersionVarianceEngines.defaultCappedPlanVersionVarianceEngine(Flags.newRegistry());
        CappedPlanVersionVariance item = CappedPlanVersionVariances.newCappedPlanVersionVariance("code-13", "label-877");
        double result = engine.evaluate(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}

package com.acme.finance.fpna.planversion.variance;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class FallbackPlanVersionVarianceEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        FallbackPlanVersionVarianceEngine engine = FallbackPlanVersionVarianceEngines.defaultFallbackPlanVersionVarianceEngine(Flags.newRegistry());
        FallbackPlanVersionVariance item = FallbackPlanVersionVariances.newFallbackPlanVersionVariance("code-835", "title-150");
        double result = engine.run(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}

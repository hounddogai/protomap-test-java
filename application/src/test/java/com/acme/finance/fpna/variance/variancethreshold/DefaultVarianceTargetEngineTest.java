package com.acme.finance.fpna.variance.variancethreshold;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class DefaultVarianceTargetEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        DefaultVarianceTargetEngine engine = DefaultVarianceTargetEngines.defaultDefaultVarianceTargetEngine(Flags.newRegistry());
        DefaultVarianceTarget item = DefaultVarianceTargets.newDefaultVarianceTarget("code-293", "name-866");
        double result = engine.run(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}

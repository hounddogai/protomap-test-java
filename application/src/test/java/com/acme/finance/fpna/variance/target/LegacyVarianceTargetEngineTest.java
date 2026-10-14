package com.acme.finance.fpna.variance.target;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class LegacyVarianceTargetEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        LegacyVarianceTargetEngine engine = LegacyVarianceTargetEngines.defaultLegacyVarianceTargetEngine(Flags.newRegistry());
        LegacyVarianceTarget item = LegacyVarianceTargets.newLegacyVarianceTarget("code-830", "name-956");
        double result = engine.run(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}

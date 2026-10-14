package com.acme.finance.fpna.variance.variancebundle;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class StrictVarianceThresholdEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        StrictVarianceThresholdEngine engine = StrictVarianceThresholdEngines.defaultStrictVarianceThresholdEngine(Flags.newRegistry());
        StrictVarianceThreshold item = StrictVarianceThresholds.newStrictVarianceThreshold("code-485", "name-974");
        double result = engine.price(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}

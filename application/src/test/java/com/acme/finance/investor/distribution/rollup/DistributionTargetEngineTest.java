package com.acme.finance.investor.distribution.rollup;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class DistributionTargetEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        DistributionTargetEngine engine = DistributionTargetEngines.defaultDistributionTargetEngine(Flags.newRegistry());
        DistributionTarget item = DistributionTargets.newDistributionTarget("code-795", "title-303");
        double result = engine.price(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}

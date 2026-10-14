package com.acme.finance.investor.distribution.adjustment;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class DistributionBundleEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        DistributionBundleEngine engine = DistributionBundleEngines.defaultDistributionBundleEngine(Flags.newRegistry());
        DistributionBundle item = DistributionBundles.newDistributionBundle("code-881", "name-476");
        double result = engine.run(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}

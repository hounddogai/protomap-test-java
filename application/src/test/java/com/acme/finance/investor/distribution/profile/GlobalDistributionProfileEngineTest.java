package com.acme.finance.investor.distribution.profile;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class GlobalDistributionProfileEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        GlobalDistributionProfileEngine engine = GlobalDistributionProfileEngines.defaultGlobalDistributionProfileEngine();
        GlobalDistributionProfile item = GlobalDistributionProfiles.newGlobalDistributionProfile("code-168", "title-672");
        double result = engine.evaluate(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}

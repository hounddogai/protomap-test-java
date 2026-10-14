package com.acme.finance.leasing.rightofuse.metric;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class RightOfUseBundleEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        RightOfUseBundleEngine engine = RightOfUseBundleEngines.defaultRightOfUseBundleEngine();
        RightOfUseBundle item = RightOfUseBundles.newRightOfUseBundle("code-781", "name-305");
        double result = engine.run(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}

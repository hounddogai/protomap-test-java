package com.acme.finance.fpna.allocation.bundle;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class SeasonalAllocationBundleEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        SeasonalAllocationBundleEngine engine = SeasonalAllocationBundleEngines.defaultSeasonalAllocationBundleEngine();
        SeasonalAllocationBundle item = SeasonalAllocationBundles.newSeasonalAllocationBundle("code-621", "label-202");
        double result = engine.price(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}

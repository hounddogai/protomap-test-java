package com.acme.finance.closeops.consolidation.snapshot;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class AdaptiveConsolidationTargetEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        AdaptiveConsolidationTargetEngine engine = AdaptiveConsolidationTargetEngines.defaultAdaptiveConsolidationTargetEngine();
        AdaptiveConsolidationTarget item = AdaptiveConsolidationTargets.newAdaptiveConsolidationTarget("code-472", "name-41");
        double result = engine.price(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}

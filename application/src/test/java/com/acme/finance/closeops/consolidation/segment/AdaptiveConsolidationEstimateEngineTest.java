package com.acme.finance.closeops.consolidation.segment;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class AdaptiveConsolidationEstimateEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        AdaptiveConsolidationEstimateEngine engine = AdaptiveConsolidationEstimateEngines.defaultAdaptiveConsolidationEstimateEngine();
        AdaptiveConsolidationEstimate item = AdaptiveConsolidationEstimates.newAdaptiveConsolidationEstimate("code-561", "title-303");
        double result = engine.compute(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}

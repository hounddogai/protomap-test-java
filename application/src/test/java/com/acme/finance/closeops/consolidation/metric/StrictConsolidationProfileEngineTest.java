package com.acme.finance.closeops.consolidation.metric;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class StrictConsolidationProfileEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        StrictConsolidationProfileEngine engine = StrictConsolidationProfileEngines.defaultStrictConsolidationProfileEngine();
        StrictConsolidationProfile item = StrictConsolidationProfiles.newStrictConsolidationProfile("code-405", "label-268");
        double result = engine.run(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}

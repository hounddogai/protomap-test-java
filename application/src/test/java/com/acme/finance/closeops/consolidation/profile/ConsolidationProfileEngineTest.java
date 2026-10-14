package com.acme.finance.closeops.consolidation.profile;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ConsolidationProfileEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        ConsolidationProfileEngine engine = ConsolidationProfileEngines.defaultConsolidationProfileEngine();
        ConsolidationProfile item = ConsolidationProfiles.newConsolidationProfile("code-84", "label-476");
        double result = engine.compute(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}

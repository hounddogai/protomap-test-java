package com.acme.finance.closeops.consolidation.bundle;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ConsolidationBundleEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        ConsolidationBundleEngine engine = ConsolidationBundleEngines.defaultConsolidationBundleEngine();
        ConsolidationBundle item = ConsolidationBundles.newConsolidationBundle("code-842", "title-163");
        double result = engine.evaluate(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}

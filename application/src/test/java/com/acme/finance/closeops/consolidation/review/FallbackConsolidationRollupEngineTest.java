package com.acme.finance.closeops.consolidation.review;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class FallbackConsolidationRollupEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        FallbackConsolidationRollupEngine engine = FallbackConsolidationRollupEngines.defaultFallbackConsolidationRollupEngine();
        FallbackConsolidationRollup item = FallbackConsolidationRollups.newFallbackConsolidationRollup("code-157", "title-302");
        double result = engine.price(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}

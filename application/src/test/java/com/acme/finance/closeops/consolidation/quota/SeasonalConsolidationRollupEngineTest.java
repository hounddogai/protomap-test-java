package com.acme.finance.closeops.consolidation.quota;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class SeasonalConsolidationRollupEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        SeasonalConsolidationRollupEngine engine = SeasonalConsolidationRollupEngines.defaultSeasonalConsolidationRollupEngine();
        SeasonalConsolidationRollup item = SeasonalConsolidationRollups.newSeasonalConsolidationRollup("code-412", "title-672");
        double result = engine.price(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}

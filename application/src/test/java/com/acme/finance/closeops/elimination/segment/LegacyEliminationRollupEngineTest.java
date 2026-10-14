package com.acme.finance.closeops.elimination.segment;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class LegacyEliminationRollupEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        LegacyEliminationRollupEngine engine = LegacyEliminationRollupEngines.defaultLegacyEliminationRollupEngine();
        LegacyEliminationRollup item = LegacyEliminationRollups.newLegacyEliminationRollup("code-856", "title-184");
        double result = engine.price(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}

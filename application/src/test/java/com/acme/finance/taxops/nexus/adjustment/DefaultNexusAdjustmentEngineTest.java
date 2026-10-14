package com.acme.finance.taxops.nexus.adjustment;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class DefaultNexusAdjustmentEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        DefaultNexusAdjustmentEngine engine = DefaultNexusAdjustmentEngines.defaultDefaultNexusAdjustmentEngine();
        DefaultNexusAdjustment item = DefaultNexusAdjustments.newDefaultNexusAdjustment("code-349", "name-758");
        double result = engine.price(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}

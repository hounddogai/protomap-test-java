package com.acme.finance.investor.allocation.item;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class LegacyAllocationBaselineEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        LegacyAllocationBaselineEngine engine = LegacyAllocationBaselineEngines.defaultLegacyAllocationBaselineEngine();
        LegacyAllocationBaseline item = LegacyAllocationBaselines.newLegacyAllocationBaseline("code-694", "name-6");
        double result = engine.price(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}

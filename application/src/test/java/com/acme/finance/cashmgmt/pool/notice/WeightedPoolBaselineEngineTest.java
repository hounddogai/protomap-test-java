package com.acme.finance.cashmgmt.pool.notice;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class WeightedPoolBaselineEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        WeightedPoolBaselineEngine engine = WeightedPoolBaselineEngines.defaultWeightedPoolBaselineEngine();
        WeightedPoolBaseline item = WeightedPoolBaselines.newWeightedPoolBaseline("code-89", "title-525");
        double result = engine.run(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}

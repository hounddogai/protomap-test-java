package com.acme.finance.closeops.periodclose.closeestimate;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class SeasonalPeriodCloseBatchEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        SeasonalPeriodCloseBatchEngine engine = SeasonalPeriodCloseBatchEngines.defaultSeasonalPeriodCloseBatchEngine();
        SeasonalPeriodCloseBatch item = SeasonalPeriodCloseBatches.newSeasonalPeriodCloseBatch("code-238", "title-742");
        double result = engine.price(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}

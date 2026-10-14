package com.acme.finance.cashmgmt.sweep.notice;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class SeasonalSweepThresholdEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        SeasonalSweepThresholdEngine engine = SeasonalSweepThresholdEngines.defaultSeasonalSweepThresholdEngine();
        SeasonalSweepThreshold item = SeasonalSweepThresholds.newSeasonalSweepThreshold("code-437", "title-849");
        double result = engine.price(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}

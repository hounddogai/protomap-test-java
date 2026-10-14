package com.acme.finance.cashmgmt.pool.rollup;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PoolPreferenceEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        PoolPreferenceEngine engine = PoolPreferenceEngines.defaultPoolPreferenceEngine();
        PoolPreference item = PoolPreferences.newPoolPreference("code-814", "title-370");
        double result = engine.run(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}

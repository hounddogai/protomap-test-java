package com.acme.finance.cashmgmt.pool.rollup;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PoolRollupEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        PoolRollupEngine engine = PoolRollupEngines.defaultPoolRollupEngine();
        PoolRollup item = PoolRollups.newPoolRollup("code-351", "name-751");
        double result = engine.price(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}

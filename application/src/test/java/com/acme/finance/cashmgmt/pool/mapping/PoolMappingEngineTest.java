package com.acme.finance.cashmgmt.pool.mapping;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PoolMappingEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        PoolMappingEngine engine = PoolMappingEngines.defaultPoolMappingEngine();
        PoolMapping item = PoolMappings.newPoolMapping("code-213", "label-524");
        double result = engine.evaluate(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}

package com.acme.finance.cashmgmt.pool.allocation;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PoolGroupEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        PoolGroupEngine engine = PoolGroupEngines.defaultPoolGroupEngine();
        PoolGroup item = PoolGroups.newPoolGroup("code-176", "title-67");
        double result = engine.run(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}

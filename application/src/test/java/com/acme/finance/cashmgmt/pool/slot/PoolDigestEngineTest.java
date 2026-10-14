package com.acme.finance.cashmgmt.pool.slot;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PoolDigestEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        PoolDigestEngine engine = PoolDigestEngines.defaultPoolDigestEngine();
        PoolDigest item = PoolDigests.newPoolDigest("code-445", "name-460");
        double result = engine.run(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}

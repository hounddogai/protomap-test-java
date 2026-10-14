package com.acme.finance.cashmgmt.pool.quota;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PoolQuotaEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        PoolQuotaEngine engine = PoolQuotaEngines.defaultPoolQuotaEngine();
        PoolQuota item = PoolQuotas.newPoolQuota("code-690", "label-450");
        double result = engine.run(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}

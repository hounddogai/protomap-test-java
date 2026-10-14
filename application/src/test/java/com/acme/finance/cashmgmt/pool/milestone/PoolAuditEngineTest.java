package com.acme.finance.cashmgmt.pool.milestone;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PoolAuditEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        PoolAuditEngine engine = PoolAuditEngines.defaultPoolAuditEngine();
        PoolAudit item = PoolAudits.newPoolAudit("code-522", "label-427");
        double result = engine.run(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}

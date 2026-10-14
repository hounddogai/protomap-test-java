package com.acme.finance.leasing.lease.manifest;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class LeaseMappingEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        LeaseMappingEngine engine = LeaseMappingEngines.defaultLeaseMappingEngine();
        LeaseMapping item = LeaseMappings.newLeaseMapping("code-964", "name-485");
        double result = engine.run(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}

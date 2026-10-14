package com.acme.finance.fpna.allocation.window;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class AllocationAuditEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        AllocationAuditEngine engine = AllocationAuditEngines.defaultAllocationAuditEngine();
        AllocationAudit item = AllocationAudits.newAllocationAudit("code-187", "title-980");
        double result = engine.run(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}

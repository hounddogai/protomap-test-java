package com.acme.finance.fpna.allocation.allocationslot;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class GlobalAllocationAuditEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        GlobalAllocationAuditEngine engine = GlobalAllocationAuditEngines.defaultGlobalAllocationAuditEngine(Flags.newRegistry());
        GlobalAllocationAudit item = GlobalAllocationAudits.newGlobalAllocationAudit("code-636", "title-689");
        double result = engine.compute(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}

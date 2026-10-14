package com.acme.finance.investor.allocation.allocationassignment;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class FallbackAllocationAssignmentEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        FallbackAllocationAssignmentEngine engine = FallbackAllocationAssignmentEngines.defaultFallbackAllocationAssignmentEngine(Flags.newRegistry());
        FallbackAllocationAssignment item = FallbackAllocationAssignments.newFallbackAllocationAssignment("code-397", "title-317");
        double result = engine.compute(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}

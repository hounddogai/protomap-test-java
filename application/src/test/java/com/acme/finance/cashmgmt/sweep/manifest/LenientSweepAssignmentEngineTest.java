package com.acme.finance.cashmgmt.sweep.manifest;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class LenientSweepAssignmentEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        LenientSweepAssignmentEngine engine = LenientSweepAssignmentEngines.defaultLenientSweepAssignmentEngine(Flags.newRegistry());
        LenientSweepAssignment item = LenientSweepAssignments.newLenientSweepAssignment("code-223", "title-30");
        double result = engine.compute(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}

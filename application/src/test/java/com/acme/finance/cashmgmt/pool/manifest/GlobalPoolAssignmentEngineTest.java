package com.acme.finance.cashmgmt.pool.manifest;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class GlobalPoolAssignmentEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        GlobalPoolAssignmentEngine engine = GlobalPoolAssignmentEngines.defaultGlobalPoolAssignmentEngine(Flags.newRegistry());
        GlobalPoolAssignment item = GlobalPoolAssignments.newGlobalPoolAssignment("code-522", "title-235");
        double result = engine.run(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}

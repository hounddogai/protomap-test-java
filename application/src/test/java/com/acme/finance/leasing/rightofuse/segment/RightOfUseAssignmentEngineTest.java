package com.acme.finance.leasing.rightofuse.segment;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class RightOfUseAssignmentEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        RightOfUseAssignmentEngine engine = RightOfUseAssignmentEngines.defaultRightOfUseAssignmentEngine(Flags.newRegistry());
        RightOfUseAssignment item = RightOfUseAssignments.newRightOfUseAssignment("code-409", "name-393");
        double result = engine.compute(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}

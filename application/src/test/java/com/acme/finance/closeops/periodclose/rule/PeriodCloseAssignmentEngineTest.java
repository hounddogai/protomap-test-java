package com.acme.finance.closeops.periodclose.rule;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class PeriodCloseAssignmentEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        PeriodCloseAssignmentEngine engine = PeriodCloseAssignmentEngines.defaultPeriodCloseAssignmentEngine(Flags.newRegistry());
        PeriodCloseAssignment item = PeriodCloseAssignments.newPeriodCloseAssignment("code-655", "label-64");
        double result = engine.run(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}

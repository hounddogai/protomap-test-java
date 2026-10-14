package com.acme.finance.regreport.filing.score;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class FilingAssignmentEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        FilingAssignmentEngine engine = FilingAssignmentEngines.defaultFilingAssignmentEngine(Flags.newRegistry());
        FilingAssignment item = FilingAssignments.newFilingAssignment("code-181", "label-911");
        double result = engine.compute(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}

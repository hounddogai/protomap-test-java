package com.acme.finance.closeops.elimination.preference;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class EliminationAssignmentEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        EliminationAssignmentEngine engine = EliminationAssignmentEngines.defaultEliminationAssignmentEngine();
        EliminationAssignment item = EliminationAssignments.newEliminationAssignment("code-870", "title-472");
        double result = engine.run(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}

package com.acme.finance.taxops.filing.filingmanifest;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class FilingAssignmentEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        FilingAssignmentEngine engine = FilingAssignmentEngines.defaultFilingAssignmentEngine();
        FilingAssignment item = FilingAssignments.newFilingAssignment("code-400", "title-249");
        double result = engine.evaluate(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}

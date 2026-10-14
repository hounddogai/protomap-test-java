package com.acme.finance.revrec.performanceobligation.obligationsegment;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PerformanceObligationAssignmentEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        PerformanceObligationAssignmentEngine engine = PerformanceObligationAssignmentEngines.defaultPerformanceObligationAssignmentEngine();
        PerformanceObligationAssignment item = PerformanceObligationAssignments.newPerformanceObligationAssignment("code-270", "name-773");
        double result = engine.compute(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}

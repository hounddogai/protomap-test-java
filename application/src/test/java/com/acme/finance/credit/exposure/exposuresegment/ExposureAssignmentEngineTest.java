package com.acme.finance.credit.exposure.exposuresegment;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ExposureAssignmentEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        ExposureAssignmentEngine engine = ExposureAssignmentEngines.defaultExposureAssignmentEngine();
        ExposureAssignment item = ExposureAssignments.newExposureAssignment("code-724", "label-807");
        double result = engine.evaluate(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}

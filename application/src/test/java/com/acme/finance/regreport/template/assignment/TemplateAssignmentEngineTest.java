package com.acme.finance.regreport.template.assignment;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class TemplateAssignmentEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        TemplateAssignmentEngine engine = TemplateAssignmentEngines.defaultTemplateAssignmentEngine();
        TemplateAssignment item = TemplateAssignments.newTemplateAssignment("code-670", "name-839");
        double result = engine.run(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}

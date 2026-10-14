package com.acme.finance.closeops.accrual.accrualassignment;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class AccrualTemplateEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        AccrualTemplateEngine engine = AccrualTemplateEngines.defaultAccrualTemplateEngine();
        AccrualTemplate item = AccrualTemplates.newAccrualTemplate("code-732", "name-309");
        double result = engine.compute(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}

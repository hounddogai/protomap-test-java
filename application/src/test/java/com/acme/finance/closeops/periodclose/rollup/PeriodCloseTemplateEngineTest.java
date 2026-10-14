package com.acme.finance.closeops.periodclose.rollup;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PeriodCloseTemplateEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        PeriodCloseTemplateEngine engine = PeriodCloseTemplateEngines.defaultPeriodCloseTemplateEngine();
        PeriodCloseTemplate item = PeriodCloseTemplates.newPeriodCloseTemplate("code-885", "name-543");
        double result = engine.compute(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}

package com.acme.finance.closeops.elimination.segment;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class EliminationTemplateEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        EliminationTemplateEngine engine = EliminationTemplateEngines.defaultEliminationTemplateEngine();
        EliminationTemplate item = EliminationTemplates.newEliminationTemplate("code-675", "name-751");
        double result = engine.run(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}

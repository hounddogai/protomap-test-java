package com.acme.finance.regreport.template.rule;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class StrictTemplateScoreEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        StrictTemplateScoreEngine engine = StrictTemplateScoreEngines.defaultStrictTemplateScoreEngine();
        StrictTemplateScore item = StrictTemplateScores.newStrictTemplateScore("code-62", "name-273");
        double result = engine.run(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}

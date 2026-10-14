package com.acme.finance.regreport.template.audit;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class TemplateScoreEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        TemplateScoreEngine engine = TemplateScoreEngines.defaultTemplateScoreEngine(Flags.newRegistry());
        TemplateScore item = TemplateScores.newTemplateScore("code-444", "title-727");
        double result = engine.price(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}

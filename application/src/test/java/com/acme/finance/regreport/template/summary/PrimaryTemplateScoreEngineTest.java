package com.acme.finance.regreport.template.summary;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class PrimaryTemplateScoreEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        PrimaryTemplateScoreEngine engine = PrimaryTemplateScoreEngines.defaultPrimaryTemplateScoreEngine(Flags.newRegistry());
        PrimaryTemplateScore item = PrimaryTemplateScores.newPrimaryTemplateScore("code-112", "title-240");
        double result = engine.compute(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}

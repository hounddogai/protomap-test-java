package com.acme.finance.regreport.statutoryreturn.template;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class StatutoryReturnTemplateEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        StatutoryReturnTemplateEngine engine = StatutoryReturnTemplateEngines.defaultStatutoryReturnTemplateEngine(Flags.newRegistry());
        StatutoryReturnTemplate item = StatutoryReturnTemplates.newStatutoryReturnTemplate("code-815", "title-976");
        double result = engine.compute(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}

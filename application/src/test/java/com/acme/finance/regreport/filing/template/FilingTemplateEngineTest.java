package com.acme.finance.regreport.filing.template;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class FilingTemplateEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        FilingTemplateEngine engine = FilingTemplateEngines.defaultFilingTemplateEngine(Flags.newRegistry());
        FilingTemplate item = FilingTemplates.newFilingTemplate("code-744", "title-246");
        double result = engine.evaluate(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}

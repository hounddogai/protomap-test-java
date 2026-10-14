package com.acme.finance.regreport.template.preference;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class TemplateEntryEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        TemplateEntryEngine engine = TemplateEntryEngines.defaultTemplateEntryEngine();
        TemplateEntry item = TemplateEntries.newTemplateEntry("code-617", "label-870");
        double result = engine.run(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}

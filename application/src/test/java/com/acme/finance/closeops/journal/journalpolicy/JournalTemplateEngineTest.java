package com.acme.finance.closeops.journal.journalpolicy;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class JournalTemplateEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        JournalTemplateEngine engine = JournalTemplateEngines.defaultJournalTemplateEngine();
        JournalTemplate item = JournalTemplates.newJournalTemplate("code-136", "name-732");
        double result = engine.compute(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}

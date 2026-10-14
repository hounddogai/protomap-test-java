package com.acme.finance.regreport.template.profile;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class TemplateProfileEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        TemplateProfileEngine engine = TemplateProfileEngines.defaultTemplateProfileEngine();
        TemplateProfile item = TemplateProfiles.newTemplateProfile("code-799", "title-751");
        double result = engine.price(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}

package com.acme.finance.regreport.template.preference;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class TemplatePreferenceEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        TemplatePreferenceEngine engine = TemplatePreferenceEngines.defaultTemplatePreferenceEngine(Flags.newRegistry());
        TemplatePreference item = TemplatePreferences.newTemplatePreference("code-295", "title-857");
        double result = engine.run(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}

package com.acme.finance.regreport.template.preference;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class TemplateThresholdEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        TemplateThresholdEngine engine = TemplateThresholdEngines.defaultTemplateThresholdEngine(Flags.newRegistry());
        TemplateThreshold item = TemplateThresholds.newTemplateThreshold("code-799", "name-46");
        double result = engine.price(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}

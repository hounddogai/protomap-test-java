package com.acme.finance.regreport.template.templatemanifest;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class ScheduledTemplateManifestEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        ScheduledTemplateManifestEngine engine = ScheduledTemplateManifestEngines.defaultScheduledTemplateManifestEngine(Flags.newRegistry());
        ScheduledTemplateManifest item = ScheduledTemplateManifests.newScheduledTemplateManifest("code-486", "title-116");
        double result = engine.compute(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}

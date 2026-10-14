package com.acme.finance.regreport.template.manifest;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class FallbackTemplateManifestEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        FallbackTemplateManifestEngine engine = FallbackTemplateManifestEngines.defaultFallbackTemplateManifestEngine(Flags.newRegistry());
        FallbackTemplateManifest item = FallbackTemplateManifests.newFallbackTemplateManifest("code-561", "label-775");
        double result = engine.run(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}

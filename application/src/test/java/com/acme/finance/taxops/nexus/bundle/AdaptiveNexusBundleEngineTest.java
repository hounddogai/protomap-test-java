package com.acme.finance.taxops.nexus.bundle;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class AdaptiveNexusBundleEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        AdaptiveNexusBundleEngine engine = AdaptiveNexusBundleEngines.defaultAdaptiveNexusBundleEngine(Flags.newRegistry());
        AdaptiveNexusBundle item = AdaptiveNexusBundles.newAdaptiveNexusBundle("code-234", "label-738");
        double result = engine.run(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}

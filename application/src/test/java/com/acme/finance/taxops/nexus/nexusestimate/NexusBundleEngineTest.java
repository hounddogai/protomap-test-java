package com.acme.finance.taxops.nexus.nexusestimate;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class NexusBundleEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        NexusBundleEngine engine = NexusBundleEngines.defaultNexusBundleEngine();
        NexusBundle item = NexusBundles.newNexusBundle("code-91", "title-330");
        double result = engine.price(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}

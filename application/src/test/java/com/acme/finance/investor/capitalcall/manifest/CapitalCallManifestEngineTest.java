package com.acme.finance.investor.capitalcall.manifest;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class CapitalCallManifestEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        CapitalCallManifestEngine engine = CapitalCallManifestEngines.defaultCapitalCallManifestEngine(Flags.newRegistry());
        CapitalCallManifest item = CapitalCallManifests.newCapitalCallManifest("code-248", "name-998");
        double result = engine.run(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}

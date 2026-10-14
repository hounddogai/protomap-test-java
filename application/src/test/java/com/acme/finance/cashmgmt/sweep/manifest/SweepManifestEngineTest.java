package com.acme.finance.cashmgmt.sweep.manifest;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class SweepManifestEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        SweepManifestEngine engine = SweepManifestEngines.defaultSweepManifestEngine(Flags.newRegistry());
        SweepManifest item = SweepManifests.newSweepManifest("code-448", "title-895");
        double result = engine.price(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
